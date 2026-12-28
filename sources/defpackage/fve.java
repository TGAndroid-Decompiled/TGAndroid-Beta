package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fve extends AnimatorListenerAdapter {
    public final byte a;
    public final nve b;

    public fve(nve nveVar, byte b) {
        this.a = b;
        this.b = nveVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nve nveVar = this.b;
        switch (b) {
            case 0:
                if (nveVar.e0 == animator) {
                    nveVar.e0 = null;
                    return;
                }
                return;
            case 1:
                if (nveVar.n0 == animator) {
                    nveVar.n0 = null;
                }
                nveVar.b(1.0f);
                return;
            default:
                if (nveVar.N == animator) {
                    nveVar.N = null;
                    return;
                }
                return;
        }
    }
}
