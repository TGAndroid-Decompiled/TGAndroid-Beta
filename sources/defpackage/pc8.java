package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class pc8 implements ValueAnimator.AnimatorUpdateListener {
    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a21 a21Var;
        Drawable[] drawableArr = PhotoViewer.d9;
        w21 w21Var = w21.x;
        if (w21Var != null && (a21Var = w21Var.e) != null) {
            a21Var.updatePosition();
        }
    }
}
