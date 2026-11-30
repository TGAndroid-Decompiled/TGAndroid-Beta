package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class m0a extends AnimatorListenerAdapter {
    public final byte a;
    public final le8 b;

    public m0a(le8 le8Var, byte b) {
        this.a = b;
        this.b = le8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        le8 le8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) le8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                ie8 ie8Var = secretMediaViewer.Z;
                ie8Var.l0 = false;
                if (ie8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) ie8Var.o0.getLayoutParams()).topMargin = ie8Var.m0;
                    ie8Var.m0 = -1;
                    ie8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) le8Var.b).Y.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ie8 ie8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = ie8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(ie8Var, null);
                        return;
                    } catch (Exception e) {
                        yc4.g(e, true);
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
