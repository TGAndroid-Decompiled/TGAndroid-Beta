package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class e09 extends rre {
    public final y2b e0;
    public final int f0;
    public final nv8 g0;

    public e09(int i, wue wueVar, Context context) {
        super(context, wueVar);
        int i2;
        this.e0 = new y2b(1, 15);
        this.g0 = new nv8(this, (byte) 6);
        if (i == 1) {
            i2 = ave.Ok;
        } else {
            i2 = ave.vk;
        }
        this.f0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = a3i.e(131072);
        nv8 nv8Var = this.g0;
        if (e) {
            y2b y2bVar = this.e0;
            y2bVar.d();
            y2bVar.a(canvas, ave.v0(null, this.f0, false));
            sh2.e().a(15, nv8Var);
        } else {
            sh2.e().h(nv8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sh2.e().h(this.g0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        d79 d79Var = this.e;
        float width = (d79Var.getWidth() / 2.0f) + d79Var.getX();
        float y = d79Var.getY();
        float height = ((d79Var.getHeight() / 2.0f) + (y + d79Var.getPaddingTop())) - pm.M(3.0f);
        RectF rectF = pm.P;
        rectF.set(width - pm.M(16.0f), height - pm.M(16.0f), width + pm.M(16.0f), height + pm.M(16.0f));
        this.e0.g(rectF);
    }
}
