package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class b55 extends b61 {
    public final RectF m0;
    public boolean n0;
    public float o0;
    public final gf1 p0;

    public b55(Context context, hvb hvbVar) {
        super(hvbVar, context, true);
        this.m0 = new RectF();
        gf1 gf1Var = new gf1();
        this.p0 = gf1Var;
        gf1Var.n = 1.2f;
        gf1Var.k = false;
        gf1Var.m = 4.0f;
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
        qr8.d().f((-getMeasuredWidth()) * 0.1f * this.o0, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, pl.M(8.0f), pl.M(8.0f), qr8.d().e());
        int measuredWidth = getMeasuredWidth();
        gf1 gf1Var = this.p0;
        gf1Var.f = measuredWidth;
        gf1Var.a(pl.M(8.0f), canvas, rectF, null);
        super.onDraw(canvas);
        invalidate();
    }
}
