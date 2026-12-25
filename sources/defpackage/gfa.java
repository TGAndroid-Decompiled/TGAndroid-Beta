package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class gfa extends AnimatorListenerAdapter {
    public final byte a;
    public final js8 b;

    public gfa(js8 js8Var, byte b) {
        this.a = b;
        this.b = js8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        js8 js8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) js8Var.b;
                secretMediaViewer.b0.getNextView().setText((CharSequence) null);
                gs8 gs8Var = secretMediaViewer.c0;
                gs8Var.o0 = false;
                if (gs8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) gs8Var.r0.getLayoutParams()).topMargin = gs8Var.p0;
                    gs8Var.p0 = -1;
                    gs8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) js8Var.b).b0.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                gs8 gs8Var = ((SecretMediaViewer) this.b.b).c0;
                Method method = gs8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(gs8Var, null);
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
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
