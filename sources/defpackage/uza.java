package defpackage;

import android.graphics.Paint;
public final class uza extends cb6 {
    public final Paint q;
    public int r;
    public final rxb s;

    public uza(zl1 zl1Var, rxb rxbVar) {
        super(zl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = rxbVar;
        this.c.setStrokeWidth(bm.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.r = hp2.f(0.3f, vxb.u0(vxb.X5, this.s), this.m);
    }
}
