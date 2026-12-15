package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oac extends AnimatorListenerAdapter {
    public final byte a;
    public final wac b;

    public oac(wac wacVar, byte b) {
        this.a = b;
        this.b = wacVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wac wacVar = this.b;
        switch (b) {
            case 0:
                if (wacVar.b0 == animator) {
                    wacVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (wacVar.k0 == animator) {
                    wacVar.k0 = null;
                }
                wacVar.b(1.0f);
                return;
            default:
                if (wacVar.K == animator) {
                    wacVar.K = null;
                    return;
                }
                return;
        }
    }
}
