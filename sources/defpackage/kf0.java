package defpackage;

import android.graphics.Paint;
public final class kf0 extends x86 {
    public final hvb q;
    public final Paint r;
    public int s;

    public kf0(ol1 ol1Var, hvb hvbVar) {
        super(ol1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = hvbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = mo2.f(0.3f, lvb.v0(lvb.d6, this.q), this.m);
    }
}
