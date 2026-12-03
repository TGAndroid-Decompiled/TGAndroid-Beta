package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class fl6 extends AnimatorListenerAdapter {
    public final byte a;
    public final gl6 b;

    public fl6(gl6 gl6Var, byte b) {
        this.a = b;
        this.b = gl6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gl6 gl6Var = this.b;
        switch (b) {
            case 0:
                if (pl.C1()) {
                    gl6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (gl6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) gl6Var.getParent()).removeView(gl6Var);
                }
                gl6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                gl6 gl6Var = this.b;
                gl6Var.c.setVisibility(8);
                int measuredWidth = (int) (gl6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (gl6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(wtb.w0(null, wtb.d6, false));
                gl6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                gl6Var.d.setBackground(new BitmapDrawable(gl6Var.getContext().getResources(), createBitmap));
                gl6Var.d.setAlpha(0.0f);
                gl6Var.d.setVisibility(0);
                gl6Var.b.addView(gl6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
