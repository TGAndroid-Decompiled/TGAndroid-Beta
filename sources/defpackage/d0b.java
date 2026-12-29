package defpackage;

import android.graphics.Paint;
public final class d0b extends nb6 {
    public final Paint q;
    public int r;
    public final ule s;

    public d0b(dm1 dm1Var, ule uleVar) {
        super(dm1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = uleVar;
        this.c.setStrokeWidth(nm.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.r = so2.f(0.3f, yle.u0(yle.X5, this.s), this.m);
    }
}
