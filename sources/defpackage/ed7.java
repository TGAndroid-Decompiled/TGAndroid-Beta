package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class ed7 extends aa2 {
    public final id7 B0;

    public ed7(id7 id7Var, Context context) {
        super(context, null, false, null);
        this.B0 = id7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        id7 id7Var = this.B0;
        id7Var.X.i0(id7Var.c0.getAvatarImageView().getX(), id7Var.c0.getAvatarImageView().getY(), id7Var.c0.getAvatarImageView().getWidth(), id7Var.c0.getAvatarImageView().getHeight());
        if (id7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, id7Var.X.r(), id7Var.X.s());
            id7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (id7Var.Y) {
            int r = (int) (id7Var.X.r() - (vxb.R0.getIntrinsicWidth() / 2));
            int s = (int) (id7Var.X.s() - (vxb.R0.getIntrinsicHeight() / 2));
            Drawable drawable = vxb.R0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, vxb.R0.getIntrinsicHeight() + s);
            vxb.R0.draw(canvas);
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
