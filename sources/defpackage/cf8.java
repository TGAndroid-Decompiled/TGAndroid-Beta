package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class cf8 implements ValueAnimator.AnimatorUpdateListener {
    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        l21 l21Var;
        Drawable[] drawableArr = PhotoViewer.e9;
        h31 h31Var = h31.x;
        if (h31Var != null && (l21Var = h31Var.e) != null) {
            l21Var.updatePosition();
        }
    }
}
