package defpackage;

import android.graphics.Paint;
public final class fg0 extends c86 {
    public final wue q;
    public final Paint r;
    public int s;

    public fg0(kl1 kl1Var, wue wueVar) {
        super(kl1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = wueVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = en2.f(0.3f, ave.u0(ave.X5, this.q), this.m);
    }
}
