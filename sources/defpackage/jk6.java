package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class jk6 extends AnimatorListenerAdapter {
    public final byte a;
    public final kk6 b;

    public jk6(kk6 kk6Var, byte b) {
        this.a = b;
        this.b = kk6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kk6 kk6Var = this.b;
        switch (b) {
            case 0:
                if (gl.B1()) {
                    kk6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (kk6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kk6Var.getParent()).removeView(kk6Var);
                }
                kk6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                kk6 kk6Var = this.b;
                kk6Var.c.setVisibility(8);
                int measuredWidth = (int) (kk6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (kk6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(zsb.w0(null, zsb.d6, false));
                kk6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                kk6Var.d.setBackground(new BitmapDrawable(kk6Var.getContext().getResources(), createBitmap));
                kk6Var.d.setAlpha(0.0f);
                kk6Var.d.setVisibility(0);
                kk6Var.b.addView(kk6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
