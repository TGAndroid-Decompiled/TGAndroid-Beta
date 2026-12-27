package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f4e extends AnimatorListenerAdapter {
    public final byte a;
    public final n4e b;

    public f4e(n4e n4eVar, byte b) {
        this.a = b;
        this.b = n4eVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n4e n4eVar = this.b;
        switch (b) {
            case 0:
                if (n4eVar.e0 == animator) {
                    n4eVar.e0 = null;
                    return;
                }
                return;
            case 1:
                if (n4eVar.n0 == animator) {
                    n4eVar.n0 = null;
                }
                n4eVar.b(1.0f);
                return;
            default:
                if (n4eVar.N == animator) {
                    n4eVar.N = null;
                    return;
                }
                return;
        }
    }
}
