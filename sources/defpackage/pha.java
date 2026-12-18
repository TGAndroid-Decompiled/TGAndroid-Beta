package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pha extends AnimatorListenerAdapter {
    public final byte a;
    public final rha b;

    public pha(rha rhaVar, byte b) {
        this.a = b;
        this.b = rhaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rha rhaVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                rhaVar.K = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                rhaVar.K = null;
                return;
            default:
                super.onAnimationEnd(animator);
                rhaVar.P = 0.0f;
                rhaVar.K = null;
                rhaVar.O = false;
                rhaVar.d(true, false);
                return;
        }
    }
}
