package defpackage;

import android.graphics.Paint;
public final class uf0 extends ga6 {
    public final ewb q;
    public final Paint r;
    public int s;

    public uf0(wl1 wl1Var, ewb ewbVar) {
        super(wl1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = ewbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = vo2.f(0.3f, jwb.w0(jwb.d6, this.q), this.m);
    }
}
