package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d6c extends AnimatorListenerAdapter {
    public final byte a;
    public final l6c b;

    public d6c(l6c l6cVar, byte b) {
        this.a = b;
        this.b = l6cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                if (l6cVar.b0 == animator) {
                    l6cVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (l6cVar.k0 == animator) {
                    l6cVar.k0 = null;
                }
                l6cVar.b(1.0f);
                return;
            default:
                if (l6cVar.K == animator) {
                    l6cVar.K = null;
                    return;
                }
                return;
        }
    }
}
