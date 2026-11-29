package defpackage;

import android.graphics.Paint;
public final class mf0 extends m66 {
    public final wqb q;
    public final Paint r;
    public int s;

    public mf0(nl1 nl1Var, wqb wqbVar) {
        super(nl1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = wqbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = co2.f(0.3f, brb.v0(brb.d6, this.q), this.m);
    }
}
