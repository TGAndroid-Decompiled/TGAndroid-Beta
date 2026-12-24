package defpackage;

import android.graphics.Paint;
public final class r9b extends uh6 {
    public final Paint q;
    public int r;
    public final h8c s;

    public r9b(tn1 tn1Var, h8c h8cVar) {
        super(tn1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = h8cVar;
        this.c.setStrokeWidth(cn.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.r = or2.f(0.3f, l8c.u0(l8c.X5, this.s), this.m);
    }
}
