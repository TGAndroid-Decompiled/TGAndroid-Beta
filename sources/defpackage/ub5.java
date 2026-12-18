package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class ub5 extends f71 {
    public final RectF p0;
    public boolean q0;
    public float r0;
    public final lg1 s0;

    public ub5(Context context, f6c f6cVar) {
        super(f6cVar, context, true);
        this.p0 = new RectF();
        lg1 lg1Var = new lg1();
        this.s0 = lg1Var;
        lg1Var.n = 1.2f;
        lg1Var.k = false;
        lg1Var.m = 4.0f;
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
        q09.d().f((-getMeasuredWidth()) * 0.1f * this.r0, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), q09.d().e());
        int measuredWidth = getMeasuredWidth();
        lg1 lg1Var = this.s0;
        lg1Var.f = measuredWidth;
        lg1Var.a(cm.M(8.0f), canvas, rectF, null);
        super.onDraw(canvas);
        invalidate();
    }
}
