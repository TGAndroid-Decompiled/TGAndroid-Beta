package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mac extends AnimatorListenerAdapter {
    public final byte a;
    public final uac b;

    public mac(uac uacVar, byte b) {
        this.a = b;
        this.b = uacVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uac uacVar = this.b;
        switch (b) {
            case 0:
                if (uacVar.b0 == animator) {
                    uacVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (uacVar.k0 == animator) {
                    uacVar.k0 = null;
                }
                uacVar.b(1.0f);
                return;
            default:
                if (uacVar.K == animator) {
                    uacVar.K = null;
                    return;
                }
                return;
        }
    }
}
