package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class qr8 extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final PhotoViewer c;

    public qr8(PhotoViewer photoViewer, int i, byte b) {
        this.a = b;
        this.c = photoViewer;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        byte b2 = this.b;
        PhotoViewer photoViewer = this.c;
        switch (b) {
            case 0:
                rr8 rr8Var = photoViewer.R1;
                rr8Var.e.setVisibility(0);
                FrameLayout frameLayout = rr8Var.r;
                frameLayout.setVisibility(0);
                frameLayout.setTranslationY(cm.M(18.0f));
                ViewPropertyAnimator translationY = frameLayout.animate().alpha(1.0f).translationY(0.0f);
                i83 i83Var = i83.h;
                wz8.u(translationY, i83Var, 320L);
                rr8Var.x.animate().alpha(1.0f).translationX(0.0f).setInterpolator(i83Var).setDuration(320L).start();
                photoViewer.w4 = b2;
                photoViewer.s6 = null;
                photoViewer.q6 = -1;
                return;
            default:
                photoViewer.w4 = b2;
                photoViewer.s6 = null;
                photoViewer.q6 = -1;
                return;
        }
    }
}
