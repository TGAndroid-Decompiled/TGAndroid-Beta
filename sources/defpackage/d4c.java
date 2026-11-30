package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d4c extends AnimatorListenerAdapter {
    public final byte a;
    public final l4c b;

    public d4c(l4c l4cVar, byte b) {
        this.a = b;
        this.b = l4cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l4c l4cVar = this.b;
        switch (b) {
            case 0:
                if (l4cVar.b0 == animator) {
                    l4cVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (l4cVar.k0 == animator) {
                    l4cVar.k0 = null;
                }
                l4cVar.b(1.0f);
                return;
            default:
                if (l4cVar.K == animator) {
                    l4cVar.K = null;
                    return;
                }
                return;
        }
    }
}
