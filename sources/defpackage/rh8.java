package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;
public final class rh8 extends AnimatorListenerAdapter {
    public final byte a;
    public final sh8 b;

    public rh8(sh8 sh8Var, byte b) {
        this.a = b;
        this.b = sh8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sh8 sh8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) sh8Var.b;
                photoViewer.U1.getNextView().setText((CharSequence) null);
                ph8 ph8Var = photoViewer.X1;
                ph8Var.o0 = false;
                if (ph8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) ph8Var.r0.getLayoutParams()).topMargin = ph8Var.p0;
                    ph8Var.p0 = -1;
                    ph8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((PhotoViewer) sh8Var.b).U1.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ph8 ph8Var = ((PhotoViewer) this.b.b).X1;
                Method method = ph8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(ph8Var, null);
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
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
