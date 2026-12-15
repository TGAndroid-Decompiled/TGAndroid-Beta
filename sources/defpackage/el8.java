package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;
public final class el8 extends AnimatorListenerAdapter {
    public final byte a;
    public final fl8 b;

    public el8(fl8 fl8Var, byte b) {
        this.a = b;
        this.b = fl8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fl8 fl8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) fl8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                cl8 cl8Var = photoViewer.U1;
                cl8Var.l0 = false;
                if (cl8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) cl8Var.o0.getLayoutParams()).topMargin = cl8Var.m0;
                    cl8Var.m0 = -1;
                    cl8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((PhotoViewer) fl8Var.b).R1.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                cl8 cl8Var = ((PhotoViewer) this.b.b).U1;
                Method method = cl8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(cl8Var, null);
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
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
