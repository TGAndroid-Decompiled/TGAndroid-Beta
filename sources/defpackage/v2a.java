package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class v2a extends AnimatorListenerAdapter {
    public final byte a;
    public final xg8 b;

    public v2a(xg8 xg8Var, byte b) {
        this.a = b;
        this.b = xg8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xg8 xg8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) xg8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                ug8 ug8Var = secretMediaViewer.Z;
                ug8Var.l0 = false;
                if (ug8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) ug8Var.o0.getLayoutParams()).topMargin = ug8Var.m0;
                    ug8Var.m0 = -1;
                    ug8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) xg8Var.b).Y.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ug8 ug8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = ug8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(ug8Var, null);
                        return;
                    } catch (Exception e) {
                        ae4.g(e, true);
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
