package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class c87 extends l82 {
    public final g87 B0;

    public c87(g87 g87Var, Context context) {
        super(context, null, false, null);
        this.B0 = g87Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        g87 g87Var = this.B0;
        g87Var.X.i0(g87Var.c0.getAvatarImageView().getX(), g87Var.c0.getAvatarImageView().getY(), g87Var.c0.getAvatarImageView().getWidth(), g87Var.c0.getAvatarImageView().getHeight());
        if (g87Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, g87Var.X.r(), g87Var.X.s());
            g87Var.X.h(canvas, null);
            canvas.restore();
        }
        if (g87Var.Y) {
            int r = (int) (g87Var.X.r() - (pqb.T0.getIntrinsicWidth() / 2));
            int s = (int) (g87Var.X.s() - (pqb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = pqb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, pqb.T0.getIntrinsicHeight() + s);
            pqb.T0.draw(canvas);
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
