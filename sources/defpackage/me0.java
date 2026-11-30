package defpackage;

import android.graphics.Paint;
public final class me0 extends v66 {
    public final trb q;
    public final Paint r;
    public int s;

    public me0(pk1 pk1Var, trb trbVar) {
        super(pk1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = trbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = fn2.f(0.3f, xrb.v0(xrb.d6, this.q), this.m);
    }
}
