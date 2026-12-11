package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class b7d extends AnimatorListenerAdapter {
    public final byte a;
    public final c7d b;

    public b7d(c7d c7dVar, byte b) {
        this.a = b;
        this.b = c7dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c7d c7dVar = this.b;
        switch (b) {
            case 0:
                c7dVar.E = null;
                return;
            default:
                c7dVar.E = null;
                return;
        }
    }
}
