package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k5f extends AnimatorListenerAdapter {
    public final byte a;
    public final l5f b;

    public k5f(l5f l5fVar, byte b) {
        this.a = b;
        this.b = l5fVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l5f l5fVar = this.b;
        switch (b) {
            case 0:
                l5fVar.H = null;
                return;
            default:
                l5fVar.H = null;
                return;
        }
    }
}
