package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class jc7 extends aa2 {
    public final nc7 B0;

    public jc7(nc7 nc7Var, Context context) {
        super(context, null, false, null);
        this.B0 = nc7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        nc7 nc7Var = this.B0;
        nc7Var.X.i0(nc7Var.c0.getAvatarImageView().getX(), nc7Var.c0.getAvatarImageView().getY(), nc7Var.c0.getAvatarImageView().getWidth(), nc7Var.c0.getAvatarImageView().getHeight());
        if (nc7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, nc7Var.X.r(), nc7Var.X.s());
            nc7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (nc7Var.Y) {
            int r = (int) (nc7Var.X.r() - (jwb.T0.getIntrinsicWidth() / 2));
            int s = (int) (nc7Var.X.s() - (jwb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = jwb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, jwb.T0.getIntrinsicHeight() + s);
            jwb.T0.draw(canvas);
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
