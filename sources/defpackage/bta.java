package defpackage;

import android.graphics.Paint;
public final class bta extends m66 {
    public final Paint q;
    public int r;
    public final wqb s;

    public bta(nl1 nl1Var, wqb wqbVar) {
        super(nl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = wqbVar;
        this.c.setStrokeWidth(hm.N(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.r = co2.f(0.3f, brb.v0(brb.d6, this.s), this.m);
    }
}
