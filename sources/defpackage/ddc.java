package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ddc extends AnimatorListenerAdapter {
    public final byte a;
    public final ldc b;

    public ddc(ldc ldcVar, byte b) {
        this.a = b;
        this.b = ldcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ldc ldcVar = this.b;
        switch (b) {
            case 0:
                if (ldcVar.b0 == animator) {
                    ldcVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (ldcVar.k0 == animator) {
                    ldcVar.k0 = null;
                }
                ldcVar.b(1.0f);
                return;
            default:
                if (ldcVar.K == animator) {
                    ldcVar.K = null;
                    return;
                }
                return;
        }
    }
}
