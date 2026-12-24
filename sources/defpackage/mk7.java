package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class mk7 extends ec2 {
    public final qk7 E0;

    public mk7(qk7 qk7Var, Context context) {
        super(context, null, false, null);
        this.E0 = qk7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        qk7 qk7Var = this.E0;
        qk7Var.a0.h0(qk7Var.f0.getAvatarImageView().getX(), qk7Var.f0.getAvatarImageView().getY(), qk7Var.f0.getAvatarImageView().getWidth(), qk7Var.f0.getAvatarImageView().getHeight());
        if (qk7Var.c0) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, qk7Var.a0.q(), qk7Var.a0.r());
            qk7Var.a0.g(canvas);
            canvas.restore();
        }
        if (qk7Var.b0) {
            int q = (int) (qk7Var.a0.q() - (l8c.R0.getIntrinsicWidth() / 2));
            int r = (int) (qk7Var.a0.r() - (l8c.R0.getIntrinsicHeight() / 2));
            Drawable drawable = l8c.R0;
            drawable.setBounds(q, r, drawable.getIntrinsicWidth() + q, l8c.R0.getIntrinsicHeight() + r);
            l8c.R0.draw(canvas);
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
