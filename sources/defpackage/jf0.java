package defpackage;

import android.graphics.Paint;
public final class jf0 extends m86 {
    public final stb q;
    public final Paint r;
    public int s;

    public jf0(ol1 ol1Var, stb stbVar) {
        super(ol1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = stbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = lo2.f(0.3f, xtb.v0(xtb.d6, this.q), this.m);
    }
}
