package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u4d extends AnimatorListenerAdapter {
    public final byte a;
    public final v4d b;

    public u4d(v4d v4dVar, byte b) {
        this.a = b;
        this.b = v4dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v4d v4dVar = this.b;
        switch (b) {
            case 0:
                v4dVar.E = null;
                return;
            default:
                v4dVar.E = null;
                return;
        }
    }
}
