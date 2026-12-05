package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class s19 extends dsb {
    public final e7b a0;
    public final int b0;
    public final vj8 c0;

    public s19(int i, hvb hvbVar, Context context) {
        super(context, hvbVar);
        int i2;
        this.a0 = new e7b(1, 15);
        this.c0 = new vj8(this, (byte) 23);
        if (i == 1) {
            i2 = lvb.Wk;
        } else {
            i2 = lvb.Dk;
        }
        this.b0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = rc6.e(131072);
        vj8 vj8Var = this.c0;
        if (e) {
            e7b e7bVar = this.a0;
            e7bVar.d();
            e7bVar.a(canvas, lvb.w0(null, this.b0, false));
            yi2.d().a(15, vj8Var);
        } else {
            yi2.d().g(vj8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yi2.d().g(this.c0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        x89 x89Var = this.e;
        float width = (x89Var.getWidth() / 2.0f) + x89Var.getX();
        float y = x89Var.getY();
        float height = ((x89Var.getHeight() / 2.0f) + (y + x89Var.getPaddingTop())) - pl.M(3.0f);
        RectF rectF = pl.P;
        rectF.set(width - pl.M(16.0f), height - pl.M(16.0f), width + pl.M(16.0f), height + pl.M(16.0f));
        this.a0.g(rectF);
    }
}
