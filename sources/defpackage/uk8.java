package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;
public final class uk8 extends AnimatorListenerAdapter {
    public final byte a;
    public final vk8 b;

    public uk8(vk8 vk8Var, byte b) {
        this.a = b;
        this.b = vk8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vk8 vk8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) vk8Var.b;
                photoViewer.U1.getNextView().setText((CharSequence) null);
                sk8 sk8Var = photoViewer.X1;
                sk8Var.o0 = false;
                if (sk8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) sk8Var.r0.getLayoutParams()).topMargin = sk8Var.p0;
                    sk8Var.p0 = -1;
                    sk8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((PhotoViewer) vk8Var.b).U1.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                sk8 sk8Var = ((PhotoViewer) this.b.b).X1;
                Method method = sk8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(sk8Var, null);
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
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
