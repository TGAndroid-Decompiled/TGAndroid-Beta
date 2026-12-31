package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class a65 extends k61 {
    public final RectF p0;
    public boolean q0;
    public float r0;
    public final gf1 s0;

    public a65(Context context, wue wueVar) {
        super(wueVar, context, true);
        this.p0 = new RectF();
        gf1 gf1Var = new gf1();
        this.s0 = gf1Var;
        gf1Var.n = 1.2f;
        gf1Var.k = false;
        gf1Var.m = 4.0f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.q0;
        float f = this.r0;
        if (z) {
            float f2 = f + 0.016f;
            this.r0 = f2;
            if (f2 > 3.0f) {
                this.q0 = false;
            }
        } else {
            float f3 = f - 0.016f;
            this.r0 = f3;
            if (f3 < 1.0f) {
                this.q0 = true;
            }
        }
        RectF rectF = this.p0;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        kq8.d().f((-getMeasuredWidth()) * 0.1f * this.r0, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), kq8.d().e());
        int measuredWidth = getMeasuredWidth();
        gf1 gf1Var = this.s0;
        gf1Var.f = measuredWidth;
        gf1Var.a(pm.M(8.0f), canvas, rectF, null);
        super.onDraw(canvas);
        invalidate();
    }
}
