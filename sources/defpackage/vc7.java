package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class vc7 extends ca2 {
    public final zc7 B0;

    public vc7(zc7 zc7Var, Context context) {
        super(context, null, false, null);
        this.B0 = zc7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        zc7 zc7Var = this.B0;
        zc7Var.X.i0(zc7Var.c0.getAvatarImageView().getX(), zc7Var.c0.getAvatarImageView().getY(), zc7Var.c0.getAvatarImageView().getWidth(), zc7Var.c0.getAvatarImageView().getHeight());
        if (zc7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, zc7Var.X.r(), zc7Var.X.s());
            zc7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (zc7Var.Y) {
            int r = (int) (zc7Var.X.r() - (nwb.T0.getIntrinsicWidth() / 2));
            int s = (int) (zc7Var.X.s() - (nwb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = nwb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, nwb.T0.getIntrinsicHeight() + s);
            nwb.T0.draw(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.X.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0.X.K();
    }
}
