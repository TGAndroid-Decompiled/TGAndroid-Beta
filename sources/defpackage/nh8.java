package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;
public final class nh8 extends AnimatorListenerAdapter {
    public final byte a;
    public final oh8 b;

    public nh8(oh8 oh8Var, byte b) {
        this.a = b;
        this.b = oh8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oh8 oh8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) oh8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                lh8 lh8Var = photoViewer.U1;
                lh8Var.l0 = false;
                if (lh8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) lh8Var.o0.getLayoutParams()).topMargin = lh8Var.m0;
                    lh8Var.m0 = -1;
                    lh8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((PhotoViewer) oh8Var.b).R1.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                lh8 lh8Var = ((PhotoViewer) this.b.b).U1;
                Method method = lh8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(lh8Var, null);
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
