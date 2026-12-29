package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jye extends AnimatorListenerAdapter {
    public final byte a;
    public final rye b;

    public jye(rye ryeVar, byte b) {
        this.a = b;
        this.b = ryeVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rye ryeVar = this.b;
        switch (b) {
            case 0:
                if (ryeVar.e0 == animator) {
                    ryeVar.e0 = null;
                    return;
                }
                return;
            case 1:
                if (ryeVar.n0 == animator) {
                    ryeVar.n0 = null;
                }
                ryeVar.b(1.0f);
                return;
            default:
                if (ryeVar.N == animator) {
                    ryeVar.N = null;
                    return;
                }
                return;
        }
    }
}
