package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class e97 extends m82 {
    public final i97 B0;

    public e97(i97 i97Var, Context context) {
        super(context, null, false, null);
        this.B0 = i97Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        i97 i97Var = this.B0;
        i97Var.X.i0(i97Var.c0.getAvatarImageView().getX(), i97Var.c0.getAvatarImageView().getY(), i97Var.c0.getAvatarImageView().getWidth(), i97Var.c0.getAvatarImageView().getHeight());
        if (i97Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, i97Var.X.r(), i97Var.X.s());
            i97Var.X.h(canvas, null);
            canvas.restore();
        }
        if (i97Var.Y) {
            int r = (int) (i97Var.X.r() - (xrb.T0.getIntrinsicWidth() / 2));
            int s = (int) (i97Var.X.s() - (xrb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = xrb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, xrb.T0.getIntrinsicHeight() + s);
            xrb.T0.draw(canvas);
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
