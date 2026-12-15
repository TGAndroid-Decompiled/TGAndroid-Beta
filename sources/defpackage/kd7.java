package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class kd7 extends aa2 {
    public final od7 B0;

    public kd7(od7 od7Var, Context context) {
        super(context, null, false, null);
        this.B0 = od7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        od7 od7Var = this.B0;
        od7Var.X.i0(od7Var.c0.getAvatarImageView().getX(), od7Var.c0.getAvatarImageView().getY(), od7Var.c0.getAvatarImageView().getWidth(), od7Var.c0.getAvatarImageView().getHeight());
        if (od7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, od7Var.X.r(), od7Var.X.s());
            od7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (od7Var.Y) {
            int r = (int) (od7Var.X.r() - (gyb.R0.getIntrinsicWidth() / 2));
            int s = (int) (od7Var.X.s() - (gyb.R0.getIntrinsicHeight() / 2));
            Drawable drawable = gyb.R0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, gyb.R0.getIntrinsicHeight() + s);
            gyb.R0.draw(canvas);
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
