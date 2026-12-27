package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class lu6 extends AnimatorListenerAdapter {
    public final byte a;
    public final mu6 b;

    public lu6(mu6 mu6Var, byte b) {
        this.a = b;
        this.b = mu6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mu6 mu6Var = this.b;
        switch (b) {
            case 0:
                if (an.E1()) {
                    mu6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (mu6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) mu6Var.getParent()).removeView(mu6Var);
                }
                mu6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                mu6 mu6Var = this.b;
                mu6Var.c.setVisibility(8);
                int measuredWidth = (int) (mu6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (mu6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(ord.v0(null, ord.X5, false));
                mu6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                mu6Var.d.setBackground(new BitmapDrawable(mu6Var.getContext().getResources(), createBitmap));
                mu6Var.d.setAlpha(0.0f);
                mu6Var.d.setVisibility(0);
                mu6Var.b.addView(mu6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
