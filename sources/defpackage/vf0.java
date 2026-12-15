package defpackage;

import android.graphics.Paint;
public final class vf0 extends fb6 {
    public final ayb q;
    public final Paint r;
    public int s;

    public vf0(zl1 zl1Var, ayb aybVar) {
        super(zl1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = aybVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = hp2.f(0.3f, eyb.u0(eyb.X5, this.q), this.m);
    }
}
