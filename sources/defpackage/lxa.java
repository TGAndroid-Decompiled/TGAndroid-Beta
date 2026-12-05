package defpackage;

import android.graphics.Paint;
public final class lxa extends x86 {
    public final Paint q;
    public int r;
    public final hvb s;

    public lxa(ol1 ol1Var, hvb hvbVar) {
        super(ol1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = hvbVar;
        this.c.setStrokeWidth(pl.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.r = mo2.f(0.3f, lvb.v0(lvb.d6, this.s), this.m);
    }
}
