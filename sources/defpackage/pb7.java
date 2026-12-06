package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class pb7 extends y92 {
    public final tb7 B0;

    public pb7(tb7 tb7Var, Context context) {
        super(context, null, false, null);
        this.B0 = tb7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        tb7 tb7Var = this.B0;
        tb7Var.X.i0(tb7Var.c0.getAvatarImageView().getX(), tb7Var.c0.getAvatarImageView().getY(), tb7Var.c0.getAvatarImageView().getWidth(), tb7Var.c0.getAvatarImageView().getHeight());
        if (tb7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, tb7Var.X.r(), tb7Var.X.s());
            tb7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (tb7Var.Y) {
            int r = (int) (tb7Var.X.r() - (svb.T0.getIntrinsicWidth() / 2));
            int s = (int) (tb7Var.X.s() - (svb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = svb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, svb.T0.getIntrinsicHeight() + s);
            svb.T0.draw(canvas);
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
