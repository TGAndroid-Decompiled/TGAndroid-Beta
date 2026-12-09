package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k7d extends AnimatorListenerAdapter {
    public final byte a;
    public final l7d b;

    public k7d(l7d l7dVar, byte b) {
        this.a = b;
        this.b = l7dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l7d l7dVar = this.b;
        switch (b) {
            case 0:
                l7dVar.E = null;
                return;
            default:
                l7dVar.E = null;
                return;
        }
    }
}
