package defpackage;

import android.graphics.Paint;
public final class lg0 extends nb6 {
    public final ule q;
    public final Paint r;
    public int s;

    public lg0(dm1 dm1Var, ule uleVar) {
        super(dm1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = uleVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = so2.f(0.3f, yle.u0(yle.X5, this.q), this.m);
    }
}
