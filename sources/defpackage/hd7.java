package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class hd7 extends aa2 {
    public final ld7 B0;

    public hd7(ld7 ld7Var, Context context) {
        super(context, null, false, null);
        this.B0 = ld7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ld7 ld7Var = this.B0;
        ld7Var.X.i0(ld7Var.c0.getAvatarImageView().getX(), ld7Var.c0.getAvatarImageView().getY(), ld7Var.c0.getAvatarImageView().getWidth(), ld7Var.c0.getAvatarImageView().getHeight());
        if (ld7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, ld7Var.X.r(), ld7Var.X.s());
            ld7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (ld7Var.Y) {
            int r = (int) (ld7Var.X.r() - (cyb.R0.getIntrinsicWidth() / 2));
            int s = (int) (ld7Var.X.s() - (cyb.R0.getIntrinsicHeight() / 2));
            Drawable drawable = cyb.R0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, cyb.R0.getIntrinsicHeight() + s);
            cyb.R0.draw(canvas);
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
