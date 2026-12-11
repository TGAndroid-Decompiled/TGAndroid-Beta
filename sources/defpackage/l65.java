package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class l65 extends l61 {
    public final RectF m0;
    public boolean n0;
    public float o0;
    public final pf1 p0;

    public l65(Context context, ewb ewbVar) {
        super(ewbVar, context, true);
        this.m0 = new RectF();
        pf1 pf1Var = new pf1();
        this.p0 = pf1Var;
        pf1Var.n = 1.2f;
        pf1Var.k = false;
        pf1Var.m = 4.0f;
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
        ss8.d().f((-getMeasuredWidth()) * 0.1f * this.o0, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, am.M(8.0f), am.M(8.0f), ss8.d().e());
        int measuredWidth = getMeasuredWidth();
        pf1 pf1Var = this.p0;
        pf1Var.f = measuredWidth;
        pf1Var.a(am.M(8.0f), canvas, rectF, null);
        super.onDraw(canvas);
        invalidate();
    }
}
