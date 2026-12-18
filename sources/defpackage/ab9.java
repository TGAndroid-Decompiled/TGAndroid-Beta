package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class ab9 extends b3c {
    public final qhb e0;
    public final int f0;
    public final pr8 g0;

    public ab9(Context context, int i, e79 e79Var) {
        super(context, e79Var);
        int i2;
        this.e0 = new qhb(1, 15);
        this.g0 = new pr8(this, (byte) 29);
        if (i == 1) {
            i2 = j6c.Ok;
        } else {
            i2 = j6c.vk;
        }
        this.f0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = fk6.e(131072);
        pr8 pr8Var = this.g0;
        if (e) {
            qhb qhbVar = this.e0;
            qhbVar.d();
            qhbVar.a(canvas, j6c.v0(null, this.f0, false));
            wk2.e().a(15, pr8Var);
        } else {
            wk2.e().h(pr8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wk2.e().h(this.g0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ei9 ei9Var = this.e;
        float width = (ei9Var.getWidth() / 2.0f) + ei9Var.getX();
        float y = ei9Var.getY();
        float height = ((ei9Var.getHeight() / 2.0f) + (y + ei9Var.getPaddingTop())) - cm.M(3.0f);
        RectF rectF = cm.P;
        rectF.set(width - cm.M(16.0f), height - cm.M(16.0f), width + cm.M(16.0f), height + cm.M(16.0f));
        this.e0.g(rectF);
    }
}
