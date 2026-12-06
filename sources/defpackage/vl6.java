package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class vl6 extends AnimatorListenerAdapter {
    public final byte a;
    public final wl6 b;

    public vl6(wl6 wl6Var, byte b) {
        this.a = b;
        this.b = wl6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wl6 wl6Var = this.b;
        switch (b) {
            case 0:
                if (ul.C1()) {
                    wl6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (wl6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) wl6Var.getParent()).removeView(wl6Var);
                }
                wl6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                wl6 wl6Var = this.b;
                wl6Var.c.setVisibility(8);
                int measuredWidth = (int) (wl6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (wl6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(svb.x0(null, svb.d6, false));
                wl6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                wl6Var.d.setBackground(new BitmapDrawable(wl6Var.getContext().getResources(), createBitmap));
                wl6Var.d.setAlpha(0.0f);
                wl6Var.d.setVisibility(0);
                wl6Var.b.addView(wl6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
