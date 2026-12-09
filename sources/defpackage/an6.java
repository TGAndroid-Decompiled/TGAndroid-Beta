package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class an6 extends AnimatorListenerAdapter {
    public final byte a;
    public final bn6 b;

    public an6(bn6 bn6Var, byte b) {
        this.a = b;
        this.b = bn6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bn6 bn6Var = this.b;
        switch (b) {
            case 0:
                if (bm.D1()) {
                    bn6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (bn6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) bn6Var.getParent()).removeView(bn6Var);
                }
                bn6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                bn6 bn6Var = this.b;
                bn6Var.c.setVisibility(8);
                int measuredWidth = (int) (bn6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (bn6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(nwb.x0(null, nwb.d6, false));
                bn6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                bn6Var.d.setBackground(new BitmapDrawable(bn6Var.getContext().getResources(), createBitmap));
                bn6Var.d.setAlpha(0.0f);
                bn6Var.d.setVisibility(0);
                bn6Var.b.addView(bn6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
