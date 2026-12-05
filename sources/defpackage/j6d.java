package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j6d extends AnimatorListenerAdapter {
    public final byte a;
    public final k6d b;

    public j6d(k6d k6dVar, byte b) {
        this.a = b;
        this.b = k6dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k6d k6dVar = this.b;
        switch (b) {
            case 0:
                k6dVar.E = null;
                return;
            default:
                k6dVar.E = null;
                return;
        }
    }
}
