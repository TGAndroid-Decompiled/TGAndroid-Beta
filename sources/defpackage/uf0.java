package defpackage;

import android.graphics.Paint;
public final class uf0 extends ia6 {
    public final iwb q;
    public final Paint r;
    public int s;

    public uf0(zl1 zl1Var, iwb iwbVar) {
        super(zl1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = iwbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = vo2.f(0.3f, nwb.w0(nwb.d6, this.q), this.m);
    }
}
