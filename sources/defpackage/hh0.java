package defpackage;

import android.graphics.Paint;
public final class hh0 extends uh6 {
    public final h8c q;
    public final Paint r;
    public int s;

    public hh0(tn1 tn1Var, h8c h8cVar) {
        super(tn1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = h8cVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = or2.f(0.3f, l8c.u0(l8c.X5, this.q), this.m);
    }
}
