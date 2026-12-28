package defpackage;

import android.graphics.Paint;
public final class lg0 extends jb6 {
    public final wie q;
    public final Paint r;
    public int s;

    public lg0(cm1 cm1Var, wie wieVar) {
        super(cm1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = wieVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = ro2.f(0.3f, aje.u0(aje.X5, this.q), this.m);
    }
}
