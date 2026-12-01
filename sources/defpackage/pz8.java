package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class pz8 extends spb {
    public final t4b a0;
    public final int b0;
    public final xi8 c0;

    public pz8(int i, vsb vsbVar, Context context) {
        super(context, vsbVar);
        int i2;
        this.a0 = new t4b(1, 15);
        this.c0 = new xi8(this, (byte) 19);
        if (i == 1) {
            i2 = zsb.Wk;
        } else {
            i2 = zsb.Dk;
        }
        this.b0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = mb6.e(131072);
        xi8 xi8Var = this.c0;
        if (e) {
            t4b t4bVar = this.a0;
            t4bVar.d();
            t4bVar.a(canvas, zsb.w0(null, this.b0, false));
            li2.d().a(15, xi8Var);
        } else {
            li2.d().g(xi8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        li2.d().g(this.c0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        r69 r69Var = this.e;
        float width = (r69Var.getWidth() / 2.0f) + r69Var.getX();
        float y = r69Var.getY();
        float height = ((r69Var.getHeight() / 2.0f) + (y + r69Var.getPaddingTop())) - gl.M(3.0f);
        RectF rectF = gl.P;
        rectF.set(width - gl.M(16.0f), height - gl.M(16.0f), width + gl.M(16.0f), height + gl.M(16.0f));
        this.a0.g(rectF);
    }
}
