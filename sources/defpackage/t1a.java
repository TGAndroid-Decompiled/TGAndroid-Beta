package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class t1a extends AnimatorListenerAdapter {
    public final byte a;
    public final tf8 b;

    public t1a(tf8 tf8Var, byte b) {
        this.a = b;
        this.b = tf8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tf8 tf8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) tf8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                qf8 qf8Var = secretMediaViewer.Z;
                qf8Var.l0 = false;
                if (qf8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) qf8Var.o0.getLayoutParams()).topMargin = qf8Var.m0;
                    qf8Var.m0 = -1;
                    qf8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) tf8Var.b).Y.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                qf8 qf8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = qf8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(qf8Var, null);
                        return;
                    } catch (Exception e) {
                        ed4.g(e, true);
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
