package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class s2a extends AnimatorListenerAdapter {
    public final byte a;
    public final ug8 b;

    public s2a(ug8 ug8Var, byte b) {
        this.a = b;
        this.b = ug8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ug8 ug8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ug8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                rg8 rg8Var = secretMediaViewer.Z;
                rg8Var.l0 = false;
                if (rg8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) rg8Var.o0.getLayoutParams()).topMargin = rg8Var.m0;
                    rg8Var.m0 = -1;
                    rg8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) ug8Var.b).Y.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                rg8 rg8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = rg8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(rg8Var, null);
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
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
