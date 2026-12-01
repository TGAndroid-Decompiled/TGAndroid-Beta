package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class tz8 extends xpb {
    public final x4b a0;
    public final int b0;
    public final bj8 c0;

    public tz8(int i, atb atbVar, Context context) {
        super(context, atbVar);
        int i2;
        this.a0 = new x4b(1, 15);
        this.c0 = new bj8(this, (byte) 19);
        if (i == 1) {
            i2 = etb.Wk;
        } else {
            i2 = etb.Dk;
        }
        this.b0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = mb6.e(131072);
        bj8 bj8Var = this.c0;
        if (e) {
            x4b x4bVar = this.a0;
            x4bVar.d();
            x4bVar.a(canvas, etb.w0(null, this.b0, false));
            li2.d().a(15, bj8Var);
        } else {
            li2.d().g(bj8Var);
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
        w69 w69Var = this.e;
        float width = (w69Var.getWidth() / 2.0f) + w69Var.getX();
        float y = w69Var.getY();
        float height = ((w69Var.getHeight() / 2.0f) + (y + w69Var.getPaddingTop())) - gl.M(3.0f);
        RectF rectF = gl.P;
        rectF.set(width - gl.M(16.0f), height - gl.M(16.0f), width + gl.M(16.0f), height + gl.M(16.0f));
        this.a0.g(rectF);
    }
}
