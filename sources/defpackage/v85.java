package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class v85 extends w61 {
    public final RectF p0;
    public boolean q0;
    public float r0;
    public final vf1 s0;

    public v85(Context context, ule uleVar) {
        super(uleVar, context, true);
        this.p0 = new RectF();
        vf1 vf1Var = new vf1();
        this.s0 = vf1Var;
        vf1Var.n = 1.2f;
        vf1Var.k = false;
        vf1Var.m = 4.0f;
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
        hv8.d().f((-getMeasuredWidth()) * 0.1f * this.r0, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), hv8.d().e());
        int measuredWidth = getMeasuredWidth();
        vf1 vf1Var = this.s0;
        vf1Var.f = measuredWidth;
        vf1Var.a(nm.M(8.0f), canvas, rectF, null);
        super.onDraw(canvas);
        invalidate();
    }
}
