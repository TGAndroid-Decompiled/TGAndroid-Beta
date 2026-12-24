package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class nr8 implements ValueAnimator.AnimatorUpdateListener {
    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a51 a51Var;
        Drawable[] drawableArr = PhotoViewer.i9;
        w51 w51Var = w51.x;
        if (w51Var != null && (a51Var = w51Var.e) != null) {
            a51Var.updatePosition();
        }
    }
}
