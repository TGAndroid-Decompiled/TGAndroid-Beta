package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k1d extends AnimatorListenerAdapter {
    public final byte a;
    public final l1d b;

    public k1d(l1d l1dVar, byte b) {
        this.a = b;
        this.b = l1dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l1d l1dVar = this.b;
        switch (b) {
            case 0:
                l1dVar.E = null;
                return;
            default:
                l1dVar.E = null;
                return;
        }
    }
}
