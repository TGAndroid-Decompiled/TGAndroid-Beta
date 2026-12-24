package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class blc extends AnimatorListenerAdapter {
    public final byte a;
    public final jlc b;

    public blc(jlc jlcVar, byte b) {
        this.a = b;
        this.b = jlcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jlc jlcVar = this.b;
        switch (b) {
            case 0:
                if (jlcVar.e0 == animator) {
                    jlcVar.e0 = null;
                    return;
                }
                return;
            case 1:
                if (jlcVar.n0 == animator) {
                    jlcVar.n0 = null;
                }
                jlcVar.b(1.0f);
                return;
            default:
                if (jlcVar.N == animator) {
                    jlcVar.N = null;
                    return;
                }
                return;
        }
    }
}
