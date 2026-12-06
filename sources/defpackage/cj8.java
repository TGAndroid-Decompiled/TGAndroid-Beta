package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;
public final class cj8 extends AnimatorListenerAdapter {
    public final byte a;
    public final dj8 b;

    public cj8(dj8 dj8Var, byte b) {
        this.a = b;
        this.b = dj8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dj8 dj8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) dj8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                aj8 aj8Var = photoViewer.U1;
                aj8Var.l0 = false;
                if (aj8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) aj8Var.o0.getLayoutParams()).topMargin = aj8Var.m0;
                    aj8Var.m0 = -1;
                    aj8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((PhotoViewer) dj8Var.b).R1.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                aj8 aj8Var = ((PhotoViewer) this.b.b).U1;
                Method method = aj8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(aj8Var, null);
                        return;
                    } catch (Exception e) {
                        if4.g(e, true);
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
