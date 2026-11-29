package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class fj6 extends AnimatorListenerAdapter {
    public final byte a;
    public final gj6 b;

    public fj6(gj6 gj6Var, byte b) {
        this.a = b;
        this.b = gj6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gj6 gj6Var = this.b;
        switch (b) {
            case 0:
                if (hm.A1()) {
                    gj6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (gj6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) gj6Var.getParent()).removeView(gj6Var);
                }
                gj6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                gj6 gj6Var = this.b;
                gj6Var.c.setVisibility(8);
                int measuredWidth = (int) (gj6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (gj6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(brb.w0(null, brb.d6, false));
                gj6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                gj6Var.d.setBackground(new BitmapDrawable(gj6Var.getContext().getResources(), createBitmap));
                gj6Var.d.setAlpha(0.0f);
                gj6Var.d.setVisibility(0);
                gj6Var.b.addView(gj6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
