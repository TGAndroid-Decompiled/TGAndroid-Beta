package defpackage;

import android.graphics.Paint;
public final class iya extends jb6 {
    public final Paint q;
    public int r;
    public final wie s;

    public iya(cm1 cm1Var, wie wieVar) {
        super(cm1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = wieVar;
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
        this.r = ro2.f(0.3f, aje.u0(aje.X5, this.s), this.m);
    }
}
