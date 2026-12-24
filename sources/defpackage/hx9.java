package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
public final class hx9 extends mw9 implements e8c, l6c {
    public final h8c n;
    public final Paint r;
    public final Paint s;
    public az9 w;
    public boolean x;

    public hx9(Context context, h8c h8cVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = h8cVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.el));
        hashSet.add(Integer.valueOf(l8c.fg));
    }

    @Override
    public final void e(int i) {
        invalidate();
    }

    @Override
    public final void g(ArrayList arrayList) {
        int i;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int h = (h() - i) / 4;
        arrayList.add(lmf.a((i + h) - cn.M(12.0f), 0, cn.M(12.0f) + (h() - h), cn.M(12.0f)));
    }

    public nn0 getRow() {
        return this.a;
    }

    public final int h() {
        int i;
        int measuredWidth = getMeasuredWidth();
        if (this.x) {
            i = this.c;
        } else {
            i = 0;
        }
        return measuredWidth - i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Canvas canvas2;
        m6c textSelectionHelper;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int h = (h() - i) / 4;
        int i2 = i + h;
        int h2 = h() - h;
        az9 az9Var = this.w;
        if (az9Var != null && (textSelectionHelper = az9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U >= textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - cn.M(12.0f), 0.0f, cn.M(12.0f) + h2, cn.M(12.0f), cn.M(6.0f), cn.M(6.0f), this.s);
                float M = (cn.M(12.0f) - cn.M(1.0f)) / 2.0f;
                RectF rectF = cn.P;
                rectF.set(i2, M, h2, cn.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, cn.M(0.5f), cn.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (cn.M(12.0f) - cn.M(1.0f)) / 2.0f;
        RectF rectF2 = cn.P;
        rectF2.set(i2, M2, h2, cn.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, cn.M(0.5f), cn.M(0.5f), this.r);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(12.0f));
    }

    @Override
    public final void updateColors() {
        int i = l8c.el;
        h8c h8cVar = this.n;
        this.r.setColor(l8c.u0(i, h8cVar));
        this.s.setColor(l8c.u0(l8c.fg, h8cVar));
    }
}
