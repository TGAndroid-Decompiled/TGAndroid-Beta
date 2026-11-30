package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class nj6 extends AnimatorListenerAdapter {
    public final byte a;
    public final oj6 b;

    public nj6(oj6 oj6Var, byte b) {
        this.a = b;
        this.b = oj6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oj6 oj6Var = this.b;
        switch (b) {
            case 0:
                if (hl.B1()) {
                    oj6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (oj6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) oj6Var.getParent()).removeView(oj6Var);
                }
                oj6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                oj6 oj6Var = this.b;
                oj6Var.c.setVisibility(8);
                int measuredWidth = (int) (oj6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (oj6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(xrb.w0(null, xrb.d6, false));
                oj6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                oj6Var.d.setBackground(new BitmapDrawable(oj6Var.getContext().getResources(), createBitmap));
                oj6Var.d.setAlpha(0.0f);
                oj6Var.d.setVisibility(0);
                oj6Var.b.addView(oj6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
