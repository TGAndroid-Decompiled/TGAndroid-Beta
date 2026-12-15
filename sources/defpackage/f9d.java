package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f9d extends AnimatorListenerAdapter {
    public final byte a;
    public final g9d b;

    public f9d(g9d g9dVar, byte b) {
        this.a = b;
        this.b = g9dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g9d g9dVar = this.b;
        switch (b) {
            case 0:
                g9dVar.E = null;
                return;
            default:
                g9dVar.E = null;
                return;
        }
    }
}
