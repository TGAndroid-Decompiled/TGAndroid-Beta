package defpackage;

import android.graphics.Paint;
public final class vf0 extends eb6 {
    public final yxb q;
    public final Paint r;
    public int s;

    public vf0(zl1 zl1Var, yxb yxbVar) {
        super(zl1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = yxbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = hp2.f(0.3f, cyb.u0(cyb.X5, this.q), this.m);
    }
}
