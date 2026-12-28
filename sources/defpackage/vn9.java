package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
public final class vn9 extends an9 implements tie, bhe {
    public final wie n;
    public final Paint r;
    public final Paint s;
    public mp9 w;
    public boolean x;

    public vn9(Context context, wie wieVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = wieVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.el));
        hashSet.add(Integer.valueOf(aje.fg));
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

    public nm0 getRow() {
        return this.a;
    }

    @Override
    public final void h(ArrayList arrayList) {
        int i;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int g = (g() - i) / 4;
        arrayList.add(jwh.a((i + g) - nm.M(12.0f), 0, nm.M(12.0f) + (g() - g), nm.M(12.0f)));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Canvas canvas2;
        che textSelectionHelper;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int g = (g() - i) / 4;
        int i2 = i + g;
        int g2 = g() - g;
        mp9 mp9Var = this.w;
        if (mp9Var != null && (textSelectionHelper = mp9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U >= textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - nm.M(12.0f), 0.0f, nm.M(12.0f) + g2, nm.M(12.0f), nm.M(6.0f), nm.M(6.0f), this.s);
                float M = (nm.M(12.0f) - nm.M(1.0f)) / 2.0f;
                RectF rectF = nm.P;
                rectF.set(i2, M, g2, nm.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, nm.M(0.5f), nm.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (nm.M(12.0f) - nm.M(1.0f)) / 2.0f;
        RectF rectF2 = nm.P;
        rectF2.set(i2, M2, g2, nm.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, nm.M(0.5f), nm.M(0.5f), this.r);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(12.0f));
    }

    @Override
    public final void updateColors() {
        int i = aje.el;
        wie wieVar = this.n;
        this.r.setColor(aje.u0(i, wieVar));
        this.s.setColor(aje.u0(aje.fg, wieVar));
    }
}
