package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class tb9 extends w3c {
    public final pib e0;
    public final int f0;
    public final s69 g0;

    public tb9(int i, z6c z6cVar, Context context) {
        super(context, z6cVar);
        int i2;
        this.e0 = new pib(1, 15);
        this.g0 = new s69(this, (byte) 6);
        if (i == 1) {
            i2 = d7c.Ok;
        } else {
            i2 = d7c.vk;
        }
        this.f0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = ml6.e(131072);
        s69 s69Var = this.g0;
        if (e) {
            pib pibVar = this.e0;
            pibVar.d();
            pibVar.a(canvas, d7c.v0(null, this.f0, false));
            xl2.e().a(15, s69Var);
        } else {
            xl2.e().h(s69Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xl2.e().h(this.g0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        yi9 yi9Var = this.e;
        float width = (yi9Var.getWidth() / 2.0f) + yi9Var.getX();
        float y = yi9Var.getY();
        float height = ((yi9Var.getHeight() / 2.0f) + (y + yi9Var.getPaddingTop())) - cn.M(3.0f);
        RectF rectF = cn.P;
        rectF.set(width - cn.M(16.0f), height - cn.M(16.0f), width + cn.M(16.0f), height + cn.M(16.0f));
        this.e0.g(rectF);
    }
}
