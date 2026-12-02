package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class el6 extends AnimatorListenerAdapter {
    public final byte a;
    public final fl6 b;

    public el6(fl6 fl6Var, byte b) {
        this.a = b;
        this.b = fl6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fl6 fl6Var = this.b;
        switch (b) {
            case 0:
                if (ol.B1()) {
                    fl6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (fl6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) fl6Var.getParent()).removeView(fl6Var);
                }
                fl6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                fl6 fl6Var = this.b;
                fl6Var.c.setVisibility(8);
                int measuredWidth = (int) (fl6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (fl6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(xtb.w0(null, xtb.d6, false));
                fl6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                fl6Var.d.setBackground(new BitmapDrawable(fl6Var.getContext().getResources(), createBitmap));
                fl6Var.d.setAlpha(0.0f);
                fl6Var.d.setVisibility(0);
                fl6Var.b.addView(fl6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
