package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class kk6 extends AnimatorListenerAdapter {
    public final byte a;
    public final lk6 b;

    public kk6(lk6 lk6Var, byte b) {
        this.a = b;
        this.b = lk6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lk6 lk6Var = this.b;
        switch (b) {
            case 0:
                if (gl.B1()) {
                    lk6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (lk6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) lk6Var.getParent()).removeView(lk6Var);
                }
                lk6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                lk6 lk6Var = this.b;
                lk6Var.c.setVisibility(8);
                int measuredWidth = (int) (lk6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (lk6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(ctb.w0(null, ctb.d6, false));
                lk6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                lk6Var.d.setBackground(new BitmapDrawable(lk6Var.getContext().getResources(), createBitmap));
                lk6Var.d.setAlpha(0.0f);
                lk6Var.d.setVisibility(0);
                lk6Var.b.addView(lk6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
