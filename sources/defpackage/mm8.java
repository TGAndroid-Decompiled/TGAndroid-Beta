package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;
public final class mm8 extends AnimatorListenerAdapter {
    public final byte a;
    public final nm8 b;

    public mm8(nm8 nm8Var, byte b) {
        this.a = b;
        this.b = nm8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nm8 nm8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) nm8Var.b;
                photoViewer.U1.getNextView().setText((CharSequence) null);
                km8 km8Var = photoViewer.X1;
                km8Var.o0 = false;
                if (km8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) km8Var.r0.getLayoutParams()).topMargin = km8Var.p0;
                    km8Var.p0 = -1;
                    km8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((PhotoViewer) nm8Var.b).U1.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                km8 km8Var = ((PhotoViewer) this.b.b).X1;
                Method method = km8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(km8Var, null);
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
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
