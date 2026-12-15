package defpackage;

import android.graphics.Paint;
public final class a0b extends hb6 {
    public final Paint q;
    public int r;
    public final cyb s;

    public a0b(zl1 zl1Var, cyb cybVar) {
        super(zl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = cybVar;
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
        this.r = hp2.f(0.3f, gyb.u0(gyb.X5, this.s), this.m);
    }
}
