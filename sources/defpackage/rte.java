package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rte extends AnimatorListenerAdapter {
    public final byte a;
    public final tte b;

    public rte(tte tteVar, byte b) {
        this.a = b;
        this.b = tteVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tte tteVar = this.b;
        switch (b) {
            case 0:
                tteVar.r = 0;
                tteVar.invalidate();
                return;
            default:
                tteVar.s = 0;
                tteVar.invalidate();
                return;
        }
    }
}
