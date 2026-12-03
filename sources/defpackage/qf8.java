package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class qf8 implements ValueAnimator.AnimatorUpdateListener {
    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        x21 x21Var;
        Drawable[] drawableArr = PhotoViewer.e9;
        t31 t31Var = t31.x;
        if (t31Var != null && (x21Var = t31Var.e) != null) {
            x21Var.updatePosition();
        }
    }
}
