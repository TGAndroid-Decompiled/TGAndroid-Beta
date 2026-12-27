package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class ir8 implements ValueAnimator.AnimatorUpdateListener {
    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        u41 u41Var;
        Drawable[] drawableArr = PhotoViewer.i9;
        q51 q51Var = q51.x;
        if (q51Var != null && (u41Var = q51Var.e) != null) {
            u41Var.updatePosition();
        }
    }
}
