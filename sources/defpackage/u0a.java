package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class u0a extends AnimatorListenerAdapter {
    public final byte a;
    public final ve8 b;

    public u0a(ve8 ve8Var, byte b) {
        this.a = b;
        this.b = ve8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ve8 ve8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ve8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                se8 se8Var = secretMediaViewer.Z;
                se8Var.l0 = false;
                if (se8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) se8Var.o0.getLayoutParams()).topMargin = se8Var.m0;
                    se8Var.m0 = -1;
                    se8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) ve8Var.b).Y.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                se8 se8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = se8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(se8Var, null);
                        return;
                    } catch (Exception e) {
                        fd4.g(e, true);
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
