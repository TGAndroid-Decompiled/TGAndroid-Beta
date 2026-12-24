package defpackage;

import android.graphics.Paint;
public final class vf0 extends tb6 {
    public final k0c q;
    public final Paint r;
    public int s;

    public vf0(wl1 wl1Var, k0c k0cVar) {
        super(wl1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = k0cVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = fp2.f(0.3f, p0c.u0(p0c.X5, this.q), this.m);
    }
}
