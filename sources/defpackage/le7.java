package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class le7 extends z92 {
    public final pe7 B0;

    public le7(pe7 pe7Var, Context context) {
        super(context, null, false, null);
        this.B0 = pe7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        pe7 pe7Var = this.B0;
        pe7Var.X.g0(pe7Var.c0.getAvatarImageView().getX(), pe7Var.c0.getAvatarImageView().getY(), pe7Var.c0.getAvatarImageView().getWidth(), pe7Var.c0.getAvatarImageView().getHeight());
        if (pe7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, pe7Var.X.q(), pe7Var.X.r());
            pe7Var.X.g(canvas);
            canvas.restore();
        }
        if (pe7Var.Y) {
            int q = (int) (pe7Var.X.q() - (p0c.R0.getIntrinsicWidth() / 2));
            int r = (int) (pe7Var.X.r() - (p0c.R0.getIntrinsicHeight() / 2));
            Drawable drawable = p0c.R0;
            drawable.setBounds(q, r, drawable.getIntrinsicWidth() + q, p0c.R0.getIntrinsicHeight() + r);
            p0c.R0.draw(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.X.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0.X.J();
    }
}
