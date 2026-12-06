package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class avc extends AnimatorListenerAdapter {
    public final byte a;
    public final cvc b;

    public avc(cvc cvcVar, byte b) {
        this.a = b;
        this.b = cvcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cvc cvcVar = this.b;
        switch (b) {
            case 0:
                cvcVar.r = 0;
                cvcVar.invalidate();
                return;
            default:
                cvcVar.s = 0;
                cvcVar.invalidate();
                return;
        }
    }
}
