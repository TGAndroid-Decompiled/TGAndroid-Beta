package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class aj7 extends db2 {
    public final ej7 E0;

    public aj7(ej7 ej7Var, Context context) {
        super(context, null, false, null);
        this.E0 = ej7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ej7 ej7Var = this.E0;
        ej7Var.a0.h0(ej7Var.f0.getAvatarImageView().getX(), ej7Var.f0.getAvatarImageView().getY(), ej7Var.f0.getAvatarImageView().getWidth(), ej7Var.f0.getAvatarImageView().getHeight());
        if (ej7Var.c0) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, ej7Var.a0.q(), ej7Var.a0.r());
            ej7Var.a0.g(canvas);
            canvas.restore();
        }
        if (ej7Var.b0) {
            int q = (int) (ej7Var.a0.q() - (j6c.R0.getIntrinsicWidth() / 2));
            int r = (int) (ej7Var.a0.r() - (j6c.R0.getIntrinsicHeight() / 2));
            Drawable drawable = j6c.R0;
            drawable.setBounds(q, r, drawable.getIntrinsicWidth() + q, j6c.R0.getIntrinsicHeight() + r);
            j6c.R0.draw(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0.a0.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0.a0.J();
    }
}
