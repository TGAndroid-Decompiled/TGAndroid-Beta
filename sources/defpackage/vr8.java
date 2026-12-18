package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;
public final class vr8 extends AnimatorListenerAdapter {
    public final byte a;
    public final wr8 b;

    public vr8(wr8 wr8Var, byte b) {
        this.a = b;
        this.b = wr8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wr8 wr8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) wr8Var.b;
                photoViewer.U1.getNextView().setText((CharSequence) null);
                tr8 tr8Var = photoViewer.X1;
                tr8Var.o0 = false;
                if (tr8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) tr8Var.r0.getLayoutParams()).topMargin = tr8Var.p0;
                    tr8Var.p0 = -1;
                    tr8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((PhotoViewer) wr8Var.b).U1.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                tr8 tr8Var = ((PhotoViewer) this.b.b).X1;
                Method method = tr8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(tr8Var, null);
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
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
