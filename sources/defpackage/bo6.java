package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class bo6 extends AnimatorListenerAdapter {
    public final byte a;
    public final co6 b;

    public bo6(co6 co6Var, byte b) {
        this.a = b;
        this.b = co6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        co6 co6Var = this.b;
        switch (b) {
            case 0:
                if (bm.D1()) {
                    co6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (co6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) co6Var.getParent()).removeView(co6Var);
                }
                co6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                co6 co6Var = this.b;
                co6Var.c.setVisibility(8);
                int measuredWidth = (int) (co6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (co6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(gyb.v0(null, gyb.X5, false));
                co6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                co6Var.d.setBackground(new BitmapDrawable(co6Var.getContext().getResources(), createBitmap));
                co6Var.d.setAlpha(0.0f);
                co6Var.d.setVisibility(0);
                co6Var.b.addView(co6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
