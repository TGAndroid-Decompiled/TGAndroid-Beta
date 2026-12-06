package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class q6d extends AnimatorListenerAdapter {
    public final byte a;
    public final r6d b;

    public q6d(r6d r6dVar, byte b) {
        this.a = b;
        this.b = r6dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r6d r6dVar = this.b;
        switch (b) {
            case 0:
                r6dVar.E = null;
                return;
            default:
                r6dVar.E = null;
                return;
        }
    }
}
