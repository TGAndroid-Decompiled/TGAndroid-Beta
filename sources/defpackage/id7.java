package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class id7 extends aa2 {
    public final md7 B0;

    public id7(md7 md7Var, Context context) {
        super(context, null, false, null);
        this.B0 = md7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        md7 md7Var = this.B0;
        md7Var.X.i0(md7Var.c0.getAvatarImageView().getX(), md7Var.c0.getAvatarImageView().getY(), md7Var.c0.getAvatarImageView().getWidth(), md7Var.c0.getAvatarImageView().getHeight());
        if (md7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, md7Var.X.r(), md7Var.X.s());
            md7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (md7Var.Y) {
            int r = (int) (md7Var.X.r() - (eyb.R0.getIntrinsicWidth() / 2));
            int s = (int) (md7Var.X.s() - (eyb.R0.getIntrinsicHeight() / 2));
            Drawable drawable = eyb.R0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, eyb.R0.getIntrinsicHeight() + s);
            eyb.R0.draw(canvas);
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
