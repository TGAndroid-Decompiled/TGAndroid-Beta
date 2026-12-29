package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class rk8 implements ValueAnimator.AnimatorUpdateListener {
    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        t31 t31Var;
        Drawable[] drawableArr = PhotoViewer.m9;
        o41 o41Var = o41.x;
        if (o41Var != null && (t31Var = o41Var.e) != null) {
            t31Var.updatePosition();
        }
    }
}
