package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class h55 extends g61 {
    public final RectF m0;
    public boolean n0;
    public float o0;
    public final mf1 p0;

    public h55(Context context, nvb nvbVar) {
        super(nvbVar, context, true);
        this.m0 = new RectF();
        mf1 mf1Var = new mf1();
        this.p0 = mf1Var;
        mf1Var.n = 1.2f;
        mf1Var.k = false;
        mf1Var.m = 4.0f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.n0;
        float f = this.o0;
        if (z) {
            float f2 = f + 0.016f;
            this.o0 = f2;
            if (f2 > 3.0f) {
                this.n0 = false;
            }
        } else {
            float f3 = f - 0.016f;
            this.o0 = f3;
            if (f3 < 1.0f) {
                this.n0 = true;
            }
        }
        RectF rectF = this.m0;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        xr8.d().f((-getMeasuredWidth()) * 0.1f * this.o0, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, ul.M(8.0f), ul.M(8.0f), xr8.d().e());
        int measuredWidth = getMeasuredWidth();
        mf1 mf1Var = this.p0;
        mf1Var.f = measuredWidth;
        mf1Var.a(ul.M(8.0f), canvas, rectF, null);
        super.onDraw(canvas);
        invalidate();
    }
}
