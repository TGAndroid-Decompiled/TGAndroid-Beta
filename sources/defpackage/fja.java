package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fja extends AnimatorListenerAdapter {
    public final byte a;
    public final hja b;

    public fja(hja hjaVar, byte b) {
        this.a = b;
        this.b = hjaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hja hjaVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                hjaVar.K = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                hjaVar.K = null;
                return;
            default:
                super.onAnimationEnd(animator);
                hjaVar.P = 0.0f;
                hjaVar.K = null;
                hjaVar.O = false;
                hjaVar.d(true, false);
                return;
        }
    }
}
