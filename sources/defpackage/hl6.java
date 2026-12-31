package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class hl6 extends AnimatorListenerAdapter {
    public final byte a;
    public final il6 b;

    public hl6(il6 il6Var, byte b) {
        this.a = b;
        this.b = il6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        il6 il6Var = this.b;
        switch (b) {
            case 0:
                if (pm.E1()) {
                    il6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (il6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) il6Var.getParent()).removeView(il6Var);
                }
                il6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                il6 il6Var = this.b;
                il6Var.c.setVisibility(8);
                int measuredWidth = (int) (il6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (il6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(ave.v0(null, ave.X5, false));
                il6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                il6Var.d.setBackground(new BitmapDrawable(il6Var.getContext().getResources(), createBitmap));
                il6Var.d.setAlpha(0.0f);
                il6Var.d.setVisibility(0);
                il6Var.b.addView(il6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
