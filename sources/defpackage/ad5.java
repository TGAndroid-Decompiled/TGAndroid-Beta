package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class ad5 extends d81 {
    public final RectF p0;
    public boolean q0;
    public float r0;
    public final hh1 s0;

    public ad5(Context context, z6c z6cVar) {
        super(z6cVar, context, true);
        this.p0 = new RectF();
        hh1 hh1Var = new hh1();
        this.s0 = hh1Var;
        hh1Var.n = 1.2f;
        hh1Var.k = false;
        hh1Var.m = 4.0f;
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
        e19.d().f((-getMeasuredWidth()) * 0.1f * this.r0, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), e19.d().e());
        int measuredWidth = getMeasuredWidth();
        hh1 hh1Var = this.s0;
        hh1Var.f = measuredWidth;
        hh1Var.a(cn.M(8.0f), canvas, rectF, null);
        super.onDraw(canvas);
        invalidate();
    }
}
