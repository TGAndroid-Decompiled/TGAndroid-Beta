package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class ck8 extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final PhotoViewer c;

    public ck8(PhotoViewer photoViewer, int i, byte b) {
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
                dk8 dk8Var = photoViewer.O1;
                dk8Var.e.setVisibility(0);
                FrameLayout frameLayout = dk8Var.r;
                frameLayout.setVisibility(0);
                frameLayout.setTranslationY(bm.M(18.0f));
                ViewPropertyAnimator translationY = frameLayout.animate().alpha(1.0f).translationY(0.0f);
                t63 t63Var = t63.h;
                js8.t(translationY, t63Var, 320L);
                dk8Var.x.animate().alpha(1.0f).translationX(0.0f).setInterpolator(t63Var).setDuration(320L).start();
                photoViewer.t4 = b2;
                photoViewer.p6 = null;
                photoViewer.n6 = -1;
                return;
            default:
                photoViewer.t4 = b2;
                photoViewer.p6 = null;
                photoViewer.n6 = -1;
                return;
        }
    }
}
