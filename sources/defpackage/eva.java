package defpackage;

import android.graphics.Paint;
public final class eva extends s76 {
    public final Paint q;
    public int r;
    public final ysb s;

    public eva(bl1 bl1Var, ysb ysbVar) {
        super(bl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = ysbVar;
        this.c.setStrokeWidth(gl.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.r = yn2.f(0.3f, ctb.v0(ctb.d6, this.s), this.m);
    }
}
