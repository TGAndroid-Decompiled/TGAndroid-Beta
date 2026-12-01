package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;
public final class tg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ug8 b;

    public tg8(ug8 ug8Var, byte b) {
        this.a = b;
        this.b = ug8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ug8 ug8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) ug8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                rg8 rg8Var = photoViewer.U1;
                rg8Var.l0 = false;
                if (rg8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) rg8Var.o0.getLayoutParams()).topMargin = rg8Var.m0;
                    rg8Var.m0 = -1;
                    rg8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((PhotoViewer) ug8Var.b).R1.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                rg8 rg8Var = ((PhotoViewer) this.b.b).U1;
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
