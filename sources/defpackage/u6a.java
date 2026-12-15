package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class u6a extends AnimatorListenerAdapter {
    public final byte a;
    public final zk8 b;

    public u6a(zk8 zk8Var, byte b) {
        this.a = b;
        this.b = zk8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zk8 zk8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) zk8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                wk8 wk8Var = secretMediaViewer.Z;
                wk8Var.l0 = false;
                if (wk8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) wk8Var.o0.getLayoutParams()).topMargin = wk8Var.m0;
                    wk8Var.m0 = -1;
                    wk8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) zk8Var.b).Y.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                wk8 wk8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = wk8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(wk8Var, null);
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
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
