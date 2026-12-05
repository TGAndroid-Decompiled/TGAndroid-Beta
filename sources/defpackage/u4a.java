package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class u4a extends AnimatorListenerAdapter {
    public final byte a;
    public final vi8 b;

    public u4a(vi8 vi8Var, byte b) {
        this.a = b;
        this.b = vi8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vi8 vi8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) vi8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                si8 si8Var = secretMediaViewer.Z;
                si8Var.l0 = false;
                if (si8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) si8Var.o0.getLayoutParams()).topMargin = si8Var.m0;
                    si8Var.m0 = -1;
                    si8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) vi8Var.b).Y.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                si8 si8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = si8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(si8Var, null);
                        return;
                    } catch (Exception e) {
                        ef4.g(e, true);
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
