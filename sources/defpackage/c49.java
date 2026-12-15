package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class c49 extends pub {
    public final r9b b0;
    public final int c0;
    public final dl8 d0;

    public c49(Context context, int i, f09 f09Var) {
        super(context, f09Var);
        int i2;
        this.b0 = new r9b(1, 15);
        this.d0 = new dl8(this, (byte) 28);
        if (i == 1) {
            i2 = vxb.Ok;
        } else {
            i2 = vxb.vk;
        }
        this.c0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = we6.e(131072);
        dl8 dl8Var = this.d0;
        if (e) {
            r9b r9bVar = this.b0;
            r9bVar.d();
            r9bVar.a(canvas, vxb.v0(null, this.c0, false));
            tj2.d().a(15, dl8Var);
        } else {
            tj2.d().g(dl8Var);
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
        db9 db9Var = this.e;
        float width = (db9Var.getWidth() / 2.0f) + db9Var.getX();
        float y = db9Var.getY();
        float height = ((db9Var.getHeight() / 2.0f) + (y + db9Var.getPaddingTop())) - bm.M(3.0f);
        RectF rectF = bm.P;
        rectF.set(width - bm.M(16.0f), height - bm.M(16.0f), width + bm.M(16.0f), height + bm.M(16.0f));
        this.b0.g(rectF);
    }
}
