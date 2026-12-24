package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class sc9 extends c5c {
    public final ojb e0;
    public final int f0;
    public final h99 g0;

    public sc9(int i, h8c h8cVar, Context context) {
        super(context, h8cVar);
        int i2;
        this.e0 = new ojb(1, 15);
        this.g0 = new h99(this, (byte) 4);
        if (i == 1) {
            i2 = l8c.Ok;
        } else {
            i2 = l8c.vk;
        }
        this.f0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = ol6.e(131072);
        h99 h99Var = this.g0;
        if (e) {
            ojb ojbVar = this.e0;
            ojbVar.d();
            ojbVar.a(canvas, l8c.v0(null, this.f0, false));
            zl2.e().a(15, h99Var);
        } else {
            zl2.e().h(h99Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zl2.e().h(this.g0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        yj9 yj9Var = this.e;
        float width = (yj9Var.getWidth() / 2.0f) + yj9Var.getX();
        float y = yj9Var.getY();
        float height = ((yj9Var.getHeight() / 2.0f) + (y + yj9Var.getPaddingTop())) - cn.M(3.0f);
        RectF rectF = cn.P;
        rectF.set(width - cn.M(16.0f), height - cn.M(16.0f), width + cn.M(16.0f), height + cn.M(16.0f));
        this.e0.g(rectF);
    }
}
