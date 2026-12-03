package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class j09 extends pqb {
    public final p5b a0;
    public final int b0;
    public final qj8 c0;

    public j09(int i, rtb rtbVar, Context context) {
        super(context, rtbVar);
        int i2;
        this.a0 = new p5b(1, 15);
        this.c0 = new qj8(this, (byte) 18);
        if (i == 1) {
            i2 = wtb.Wk;
        } else {
            i2 = wtb.Dk;
        }
        this.b0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = fc6.e(131072);
        qj8 qj8Var = this.c0;
        if (e) {
            p5b p5bVar = this.a0;
            p5bVar.d();
            p5bVar.a(canvas, wtb.w0(null, this.b0, false));
            yi2.d().a(15, qj8Var);
        } else {
            yi2.d().g(qj8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yi2.d().g(this.c0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        n79 n79Var = this.e;
        float width = (n79Var.getWidth() / 2.0f) + n79Var.getX();
        float y = n79Var.getY();
        float height = ((n79Var.getHeight() / 2.0f) + (y + n79Var.getPaddingTop())) - ol.M(3.0f);
        RectF rectF = ol.P;
        rectF.set(width - ol.M(16.0f), height - ol.M(16.0f), width + ol.M(16.0f), height + ol.M(16.0f));
        this.a0.g(rectF);
    }
}
