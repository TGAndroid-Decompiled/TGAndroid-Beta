package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class nq8 implements ValueAnimator.AnimatorUpdateListener {
    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        y41 y41Var;
        Drawable[] drawableArr = PhotoViewer.i9;
        u51 u51Var = u51.x;
        if (u51Var != null && (y41Var = u51Var.e) != null) {
            y41Var.updatePosition();
        }
    }
}
