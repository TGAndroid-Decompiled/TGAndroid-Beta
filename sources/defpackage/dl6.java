package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class dl6 extends AnimatorListenerAdapter {
    public final byte a;
    public final el6 b;

    public dl6(el6 el6Var, byte b) {
        this.a = b;
        this.b = el6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        el6 el6Var = this.b;
        switch (b) {
            case 0:
                if (ol.B1()) {
                    el6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (el6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) el6Var.getParent()).removeView(el6Var);
                }
                el6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                el6 el6Var = this.b;
                el6Var.c.setVisibility(8);
                int measuredWidth = (int) (el6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (el6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(wtb.w0(null, wtb.d6, false));
                el6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                el6Var.d.setBackground(new BitmapDrawable(el6Var.getContext().getResources(), createBitmap));
                el6Var.d.setAlpha(0.0f);
                el6Var.d.setVisibility(0);
                el6Var.b.addView(el6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
