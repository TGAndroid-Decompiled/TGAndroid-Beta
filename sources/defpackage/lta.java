package defpackage;

import android.graphics.Paint;
public final class lta extends c86 {
    public final Paint q;
    public int r;
    public final wue s;

    public lta(kl1 kl1Var, wue wueVar) {
        super(kl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = wueVar;
        this.c.setStrokeWidth(pm.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.r = en2.f(0.3f, ave.u0(ave.X5, this.s), this.m);
    }
}
