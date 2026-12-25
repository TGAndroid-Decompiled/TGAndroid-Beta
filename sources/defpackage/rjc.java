package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rjc extends AnimatorListenerAdapter {
    public final byte a;
    public final zjc b;

    public rjc(zjc zjcVar, byte b) {
        this.a = b;
        this.b = zjcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zjc zjcVar = this.b;
        switch (b) {
            case 0:
                if (zjcVar.e0 == animator) {
                    zjcVar.e0 = null;
                    return;
                }
                return;
            case 1:
                if (zjcVar.n0 == animator) {
                    zjcVar.n0 = null;
                }
                zjcVar.b(1.0f);
                return;
            default:
                if (zjcVar.N == animator) {
                    zjcVar.N = null;
                    return;
                }
                return;
        }
    }
}
