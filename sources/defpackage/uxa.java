package defpackage;

import android.graphics.Paint;
public final class uxa extends c96 {
    public final Paint q;
    public int r;
    public final nvb s;

    public uxa(ul1 ul1Var, nvb nvbVar) {
        super(ul1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = nvbVar;
        this.c.setStrokeWidth(ul.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.r = qo2.f(0.3f, svb.w0(svb.d6, this.s), this.m);
    }
}
