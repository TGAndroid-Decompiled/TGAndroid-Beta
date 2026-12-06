package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class gh8 implements ValueAnimator.AnimatorUpdateListener {
    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        d31 d31Var;
        Drawable[] drawableArr = PhotoViewer.e9;
        z31 z31Var = z31.x;
        if (z31Var != null && (d31Var = z31Var.e) != null) {
            d31Var.updatePosition();
        }
    }
}
