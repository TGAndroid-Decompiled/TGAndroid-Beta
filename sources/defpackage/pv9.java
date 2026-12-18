package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
public final class pv9 extends uu9 implements c6c, j4c {
    public final f6c n;
    public final Paint r;
    public final Paint s;
    public ix9 w;
    public boolean x;

    public pv9(Context context, f6c f6cVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = f6cVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.el));
        hashSet.add(Integer.valueOf(j6c.fg));
    }

    @Override
    public final void e(int i) {
        invalidate();
    }

    public final int g() {
        int i;
        int measuredWidth = getMeasuredWidth();
        if (this.x) {
            i = this.c;
        } else {
            i = 0;
        }
        return measuredWidth - i;
    }

    public mm0 getRow() {
        return this.a;
    }

    @Override
    public final void j(ArrayList arrayList) {
        int i;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int g = (g() - i) / 4;
        arrayList.add(yjf.a((i + g) - cm.M(12.0f), 0, cm.M(12.0f) + (g() - g), cm.M(12.0f)));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Canvas canvas2;
        k4c textSelectionHelper;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int g = (g() - i) / 4;
        int i2 = i + g;
        int g2 = g() - g;
        ix9 ix9Var = this.w;
        if (ix9Var != null && (textSelectionHelper = ix9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U >= textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - cm.M(12.0f), 0.0f, cm.M(12.0f) + g2, cm.M(12.0f), cm.M(6.0f), cm.M(6.0f), this.s);
                float M = (cm.M(12.0f) - cm.M(1.0f)) / 2.0f;
                RectF rectF = cm.P;
                rectF.set(i2, M, g2, cm.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, cm.M(0.5f), cm.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (cm.M(12.0f) - cm.M(1.0f)) / 2.0f;
        RectF rectF2 = cm.P;
        rectF2.set(i2, M2, g2, cm.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, cm.M(0.5f), cm.M(0.5f), this.r);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(12.0f));
    }

    @Override
    public final void updateColors() {
        int i = j6c.el;
        f6c f6cVar = this.n;
        this.r.setColor(j6c.u0(i, f6cVar));
        this.s.setColor(j6c.u0(j6c.fg, f6cVar));
    }
}
