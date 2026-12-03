package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c6c extends AnimatorListenerAdapter {
    public final byte a;
    public final k6c b;

    public c6c(k6c k6cVar, byte b) {
        this.a = b;
        this.b = k6cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k6c k6cVar = this.b;
        switch (b) {
            case 0:
                if (k6cVar.b0 == animator) {
                    k6cVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (k6cVar.k0 == animator) {
                    k6cVar.k0 = null;
                }
                k6cVar.b(1.0f);
                return;
            default:
                if (k6cVar.K == animator) {
                    k6cVar.K = null;
                    return;
                }
                return;
        }
    }
}
