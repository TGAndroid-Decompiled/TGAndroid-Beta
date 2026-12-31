package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u6f extends AnimatorListenerAdapter {
    public final byte a;
    public final b7f b;

    public u6f(b7f b7fVar, byte b) {
        this.a = b;
        this.b = b7fVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b7f b7fVar = this.b;
        switch (b) {
            case 0:
                if (b7fVar.e0 == animator) {
                    b7fVar.e0 = null;
                    return;
                }
                return;
            case 1:
                if (b7fVar.n0 == animator) {
                    b7fVar.n0 = null;
                }
                b7fVar.b(1.0f);
                return;
            default:
                if (b7fVar.N == animator) {
                    b7fVar.N = null;
                    return;
                }
                return;
        }
    }
}
