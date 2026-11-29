package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class qx8 extends tnb {
    public final s2b a0;
    public final int b0;
    public final aj8 c0;

    public qx8(int i, wqb wqbVar, Context context) {
        super(context, wqbVar);
        int i2;
        this.a0 = new s2b(1, 15);
        this.c0 = new aj8(this, (byte) 16);
        if (i == 1) {
            i2 = brb.Wk;
        } else {
            i2 = brb.Dk;
        }
        this.b0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = ga6.e(131072);
        aj8 aj8Var = this.c0;
        if (e) {
            s2b s2bVar = this.a0;
            s2bVar.d();
            s2bVar.a(canvas, brb.w0(null, this.b0, false));
            qi2.d().a(15, aj8Var);
        } else {
            qi2.d().g(aj8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        qi2.d().g(this.c0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        t49 t49Var = this.e;
        float width = (t49Var.getWidth() / 2.0f) + t49Var.getX();
        float y = t49Var.getY();
        float height = ((t49Var.getHeight() / 2.0f) + (y + t49Var.getPaddingTop())) - hm.L(3.0f);
        RectF rectF = hm.P;
        rectF.set(width - hm.L(16.0f), height - hm.L(16.0f), width + hm.L(16.0f), height + hm.L(16.0f));
        this.a0.g(rectF);
    }
}
