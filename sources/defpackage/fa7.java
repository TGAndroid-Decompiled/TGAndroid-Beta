package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class fa7 extends g92 {
    public final ja7 B0;

    public fa7(ja7 ja7Var, Context context) {
        super(context, null, false, null);
        this.B0 = ja7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ja7 ja7Var = this.B0;
        ja7Var.X.i0(ja7Var.c0.getAvatarImageView().getX(), ja7Var.c0.getAvatarImageView().getY(), ja7Var.c0.getAvatarImageView().getWidth(), ja7Var.c0.getAvatarImageView().getHeight());
        if (ja7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, ja7Var.X.r(), ja7Var.X.s());
            ja7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (ja7Var.Y) {
            int r = (int) (ja7Var.X.r() - (ctb.T0.getIntrinsicWidth() / 2));
            int s = (int) (ja7Var.X.s() - (ctb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = ctb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, ctb.T0.getIntrinsicHeight() + s);
            ctb.T0.draw(canvas);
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
