package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kac extends AnimatorListenerAdapter {
    public final byte a;
    public final sac b;

    public kac(sac sacVar, byte b) {
        this.a = b;
        this.b = sacVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sac sacVar = this.b;
        switch (b) {
            case 0:
                if (sacVar.b0 == animator) {
                    sacVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (sacVar.k0 == animator) {
                    sacVar.k0 = null;
                }
                sacVar.b(1.0f);
                return;
            default:
                if (sacVar.K == animator) {
                    sacVar.K = null;
                    return;
                }
                return;
        }
    }
}
