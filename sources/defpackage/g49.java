package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class g49 extends yub {
    public final v9b b0;
    public final int c0;
    public final hl8 d0;

    public g49(Context context, int i, l09 l09Var) {
        super(context, l09Var);
        int i2;
        this.b0 = new v9b(1, 15);
        this.d0 = new hl8(this, (byte) 28);
        if (i == 1) {
            i2 = eyb.Ok;
        } else {
            i2 = eyb.vk;
        }
        this.c0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = ze6.e(131072);
        hl8 hl8Var = this.d0;
        if (e) {
            v9b v9bVar = this.b0;
            v9bVar.d();
            v9bVar.a(canvas, eyb.v0(null, this.c0, false));
            tj2.d().a(15, hl8Var);
        } else {
            tj2.d().g(hl8Var);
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
        hb9 hb9Var = this.e;
        float width = (hb9Var.getWidth() / 2.0f) + hb9Var.getX();
        float y = hb9Var.getY();
        float height = ((hb9Var.getHeight() / 2.0f) + (y + hb9Var.getPaddingTop())) - bm.M(3.0f);
        RectF rectF = bm.P;
        rectF.set(width - bm.M(16.0f), height - bm.M(16.0f), width + bm.M(16.0f), height + bm.M(16.0f));
        this.b0.g(rectF);
    }
}
