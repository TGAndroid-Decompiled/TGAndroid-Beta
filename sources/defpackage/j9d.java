package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j9d extends AnimatorListenerAdapter {
    public final byte a;
    public final k9d b;

    public j9d(k9d k9dVar, byte b) {
        this.a = b;
        this.b = k9dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k9d k9dVar = this.b;
        switch (b) {
            case 0:
                k9dVar.E = null;
                return;
            default:
                k9dVar.E = null;
                return;
        }
    }
}
