package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class ea7 extends g92 {
    public final ia7 B0;

    public ea7(ia7 ia7Var, Context context) {
        super(context, null, false, null);
        this.B0 = ia7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ia7 ia7Var = this.B0;
        ia7Var.X.i0(ia7Var.c0.getAvatarImageView().getX(), ia7Var.c0.getAvatarImageView().getY(), ia7Var.c0.getAvatarImageView().getWidth(), ia7Var.c0.getAvatarImageView().getHeight());
        if (ia7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, ia7Var.X.r(), ia7Var.X.s());
            ia7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (ia7Var.Y) {
            int r = (int) (ia7Var.X.r() - (etb.T0.getIntrinsicWidth() / 2));
            int s = (int) (ia7Var.X.s() - (etb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = etb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, etb.T0.getIntrinsicHeight() + s);
            etb.T0.draw(canvas);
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
