package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class m3a extends AnimatorListenerAdapter {
    public final byte a;
    public final oh8 b;

    public m3a(oh8 oh8Var, byte b) {
        this.a = b;
        this.b = oh8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oh8 oh8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) oh8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                lh8 lh8Var = secretMediaViewer.Z;
                lh8Var.l0 = false;
                if (lh8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) lh8Var.o0.getLayoutParams()).topMargin = lh8Var.m0;
                    lh8Var.m0 = -1;
                    lh8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) oh8Var.b).Y.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                lh8 lh8Var = ((SecretMediaViewer) this.b.b).Z;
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
