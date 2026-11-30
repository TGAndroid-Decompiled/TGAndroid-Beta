package defpackage;

import android.graphics.Paint;
public final class aua extends v66 {
    public final Paint q;
    public int r;
    public final trb s;

    public aua(pk1 pk1Var, trb trbVar) {
        super(pk1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = trbVar;
        this.c.setStrokeWidth(hl.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.r = fn2.f(0.3f, xrb.v0(xrb.d6, this.s), this.m);
    }
}
