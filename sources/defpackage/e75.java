package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class e75 extends o61 {
    public final RectF m0;
    public boolean n0;
    public float o0;
    public final tf1 p0;

    public e75(Context context, ayb aybVar) {
        super(aybVar, context, true);
        this.m0 = new RectF();
        tf1 tf1Var = new tf1();
        this.p0 = tf1Var;
        tf1Var.n = 1.2f;
        tf1Var.k = false;
        tf1Var.m = 4.0f;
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
        wt8.d().f((-getMeasuredWidth()) * 0.1f * this.o0, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), wt8.d().e());
        int measuredWidth = getMeasuredWidth();
        tf1 tf1Var = this.p0;
        tf1Var.f = measuredWidth;
        tf1Var.a(bm.M(8.0f), canvas, rectF, null);
        super.onDraw(canvas);
        invalidate();
    }
}
