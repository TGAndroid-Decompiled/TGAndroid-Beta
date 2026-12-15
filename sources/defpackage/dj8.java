package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class dj8 implements ValueAnimator.AnimatorUpdateListener {
    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        i31 i31Var;
        Drawable[] drawableArr = PhotoViewer.f9;
        e41 e41Var = e41.x;
        if (e41Var != null && (i31Var = e41Var.e) != null) {
            i31Var.updatePosition();
        }
    }
}
