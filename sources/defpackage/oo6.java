package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class oo6 extends AnimatorListenerAdapter {
    public final byte a;
    public final po6 b;

    public oo6(po6 po6Var, byte b) {
        this.a = b;
        this.b = po6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        po6 po6Var = this.b;
        switch (b) {
            case 0:
                if (bm.E1()) {
                    po6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (po6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) po6Var.getParent()).removeView(po6Var);
                }
                po6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                po6 po6Var = this.b;
                po6Var.c.setVisibility(8);
                int measuredWidth = (int) (po6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (po6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(p0c.v0(null, p0c.X5, false));
                po6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                po6Var.d.setBackground(new BitmapDrawable(po6Var.getContext().getResources(), createBitmap));
                po6Var.d.setAlpha(0.0f);
                po6Var.d.setVisibility(0);
                po6Var.b.addView(po6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
