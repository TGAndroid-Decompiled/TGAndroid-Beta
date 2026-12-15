package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dac extends AnimatorListenerAdapter {
    public final byte a;
    public final lac b;

    public dac(lac lacVar, byte b) {
        this.a = b;
        this.b = lacVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lac lacVar = this.b;
        switch (b) {
            case 0:
                if (lacVar.b0 == animator) {
                    lacVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (lacVar.k0 == animator) {
                    lacVar.k0 = null;
                }
                lacVar.b(1.0f);
                return;
            default:
                if (lacVar.K == animator) {
                    lacVar.K = null;
                    return;
                }
                return;
        }
    }
}
