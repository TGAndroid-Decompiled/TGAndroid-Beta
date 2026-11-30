package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class ii6 extends AnimatorListenerAdapter {
    public final byte a;
    public final ji6 b;

    public ii6(ji6 ji6Var, byte b) {
        this.a = b;
        this.b = ji6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ji6 ji6Var = this.b;
        switch (b) {
            case 0:
                if (gl.B1()) {
                    ji6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (ji6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ji6Var.getParent()).removeView(ji6Var);
                }
                ji6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ji6 ji6Var = this.b;
                ji6Var.c.setVisibility(8);
                int measuredWidth = (int) (ji6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (ji6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(pqb.w0(null, pqb.d6, false));
                ji6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                ji6Var.d.setBackground(new BitmapDrawable(ji6Var.getContext().getResources(), createBitmap));
                ji6Var.d.setAlpha(0.0f);
                ji6Var.d.setVisibility(0);
                ji6Var.b.addView(ji6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
