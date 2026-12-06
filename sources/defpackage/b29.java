package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class b29 extends ksb {
    public final n7b a0;
    public final int b0;
    public final dk8 c0;

    public b29(Context context, int i, hy8 hy8Var) {
        super(context, hy8Var);
        int i2;
        this.a0 = new n7b(1, 15);
        this.c0 = new dk8(this, (byte) 23);
        if (i == 1) {
            i2 = svb.Uk;
        } else {
            i2 = svb.Bk;
        }
        this.b0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = wc6.e(131072);
        dk8 dk8Var = this.c0;
        if (e) {
            n7b n7bVar = this.a0;
            n7bVar.d();
            n7bVar.a(canvas, svb.x0(null, this.b0, false));
            dj2.d().a(15, dk8Var);
        } else {
            dj2.d().g(dk8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dj2.d().g(this.c0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g99 g99Var = this.e;
        float width = (g99Var.getWidth() / 2.0f) + g99Var.getX();
        float y = g99Var.getY();
        float height = ((g99Var.getHeight() / 2.0f) + (y + g99Var.getPaddingTop())) - ul.M(3.0f);
        RectF rectF = ul.P;
        rectF.set(width - ul.M(16.0f), height - ul.M(16.0f), width + ul.M(16.0f), height + ul.M(16.0f));
        this.a0.g(rectF);
    }
}
