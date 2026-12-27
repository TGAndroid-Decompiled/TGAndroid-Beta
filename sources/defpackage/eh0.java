package defpackage;

import android.graphics.Paint;
public final class eh0 extends nh6 {
    public final krd q;
    public final Paint r;
    public int s;

    public eh0(nn1 nn1Var, krd krdVar) {
        super(nn1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = krdVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = gr2.f(0.3f, ord.u0(ord.X5, this.q), this.m);
    }
}
