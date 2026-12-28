package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class do6 extends AnimatorListenerAdapter {
    public final byte a;
    public final eo6 b;

    public do6(eo6 eo6Var, byte b) {
        this.a = b;
        this.b = eo6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eo6 eo6Var = this.b;
        switch (b) {
            case 0:
                if (nm.E1()) {
                    eo6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (eo6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) eo6Var.getParent()).removeView(eo6Var);
                }
                eo6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                eo6 eo6Var = this.b;
                eo6Var.c.setVisibility(8);
                int measuredWidth = (int) (eo6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (eo6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(aje.v0(null, aje.X5, false));
                eo6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                eo6Var.d.setBackground(new BitmapDrawable(eo6Var.getContext().getResources(), createBitmap));
                eo6Var.d.setAlpha(0.0f);
                eo6Var.d.setVisibility(0);
                eo6Var.b.addView(eo6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
