package defpackage;

import android.graphics.Paint;
public final class k9b extends nh6 {
    public final Paint q;
    public int r;
    public final krd s;

    public k9b(nn1 nn1Var, krd krdVar) {
        super(nn1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = krdVar;
        this.c.setStrokeWidth(an.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.r = gr2.f(0.3f, ord.u0(ord.X5, this.s), this.m);
    }
}
