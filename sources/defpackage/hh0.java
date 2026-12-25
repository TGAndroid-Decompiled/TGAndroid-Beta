package defpackage;

import android.graphics.Paint;
public final class hh0 extends sh6 {
    public final z6c q;
    public final Paint r;
    public int s;

    public hh0(rn1 rn1Var, z6c z6cVar) {
        super(rn1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = z6cVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = mr2.f(0.3f, d7c.u0(d7c.X5, this.q), this.m);
    }
}
