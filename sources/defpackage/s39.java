package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class s39 extends tfe {
    public final d8b e0;
    public final int f0;
    public final qy8 g0;

    public s39(int i, wie wieVar, Context context) {
        super(context, wieVar);
        int i2;
        this.e0 = new d8b(1, 15);
        this.g0 = new qy8(this, (byte) 7);
        if (i == 1) {
            i2 = aje.Ok;
        } else {
            i2 = aje.vk;
        }
        this.f0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = crh.e(131072);
        qy8 qy8Var = this.g0;
        if (e) {
            d8b d8bVar = this.e0;
            d8bVar.d();
            d8bVar.a(canvas, aje.v0(null, this.f0, false));
            dj2.e().a(15, qy8Var);
        } else {
            dj2.e().h(qy8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dj2.e().h(this.g0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        sa9 sa9Var = this.e;
        float width = (sa9Var.getWidth() / 2.0f) + sa9Var.getX();
        float y = sa9Var.getY();
        float height = ((sa9Var.getHeight() / 2.0f) + (y + sa9Var.getPaddingTop())) - nm.M(3.0f);
        RectF rectF = nm.P;
        rectF.set(width - nm.M(16.0f), height - nm.M(16.0f), width + nm.M(16.0f), height + nm.M(16.0f));
        this.e0.g(rectF);
    }
}
