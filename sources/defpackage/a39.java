package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class a39 extends btb {
    public final e8b b0;
    public final int c0;
    public final ok8 d0;

    public a39(Context context, int i, ez8 ez8Var) {
        super(context, ez8Var);
        int i2;
        this.b0 = new e8b(1, 15);
        this.d0 = new ok8(this, (byte) 26);
        if (i == 1) {
            i2 = jwb.Uk;
        } else {
            i2 = jwb.Bk;
        }
        this.c0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = ae6.e(131072);
        ok8 ok8Var = this.d0;
        if (e) {
            e8b e8bVar = this.b0;
            e8bVar.d();
            e8bVar.a(canvas, jwb.x0(null, this.c0, false));
            hj2.d().a(15, ok8Var);
        } else {
            hj2.d().g(ok8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hj2.d().g(this.d0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ca9 ca9Var = this.e;
        float width = (ca9Var.getWidth() / 2.0f) + ca9Var.getX();
        float y = ca9Var.getY();
        float height = ((ca9Var.getHeight() / 2.0f) + (y + ca9Var.getPaddingTop())) - am.M(3.0f);
        RectF rectF = am.P;
        rectF.set(width - am.M(16.0f), height - am.M(16.0f), width + am.M(16.0f), height + am.M(16.0f));
        this.b0.g(rectF);
    }
}
