package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class gga extends AnimatorListenerAdapter {
    public final byte a;
    public final jt8 b;

    public gga(jt8 jt8Var, byte b) {
        this.a = b;
        this.b = jt8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jt8 jt8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) jt8Var.b;
                secretMediaViewer.b0.getNextView().setText((CharSequence) null);
                gt8 gt8Var = secretMediaViewer.c0;
                gt8Var.o0 = false;
                if (gt8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) gt8Var.r0.getLayoutParams()).topMargin = gt8Var.p0;
                    gt8Var.p0 = -1;
                    gt8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) jt8Var.b).b0.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                gt8 gt8Var = ((SecretMediaViewer) this.b.b).c0;
                Method method = gt8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(gt8Var, null);
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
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
