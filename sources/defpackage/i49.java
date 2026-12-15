package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class i49 extends avb {
    public final x9b b0;
    public final int c0;
    public final il8 d0;

    public i49(Context context, int i, n09 n09Var) {
        super(context, n09Var);
        int i2;
        this.b0 = new x9b(1, 15);
        this.d0 = new il8(this, (byte) 29);
        if (i == 1) {
            i2 = gyb.Ok;
        } else {
            i2 = gyb.vk;
        }
        this.c0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = bf6.e(131072);
        il8 il8Var = this.d0;
        if (e) {
            x9b x9bVar = this.b0;
            x9bVar.d();
            x9bVar.a(canvas, gyb.v0(null, this.c0, false));
            tj2.d().a(15, il8Var);
        } else {
            tj2.d().g(il8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tj2.d().g(this.d0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        jb9 jb9Var = this.e;
        float width = (jb9Var.getWidth() / 2.0f) + jb9Var.getX();
        float y = jb9Var.getY();
        float height = ((jb9Var.getHeight() / 2.0f) + (y + jb9Var.getPaddingTop())) - bm.M(3.0f);
        RectF rectF = bm.P;
        rectF.set(width - bm.M(16.0f), height - bm.M(16.0f), width + bm.M(16.0f), height + bm.M(16.0f));
        this.b0.g(rectF);
    }
}
