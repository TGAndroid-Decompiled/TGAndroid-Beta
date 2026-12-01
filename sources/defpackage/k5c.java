package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k5c extends AnimatorListenerAdapter {
    public final byte a;
    public final s5c b;

    public k5c(s5c s5cVar, byte b) {
        this.a = b;
        this.b = s5cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s5c s5cVar = this.b;
        switch (b) {
            case 0:
                if (s5cVar.b0 == animator) {
                    s5cVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (s5cVar.k0 == animator) {
                    s5cVar.k0 = null;
                }
                s5cVar.b(1.0f);
                return;
            default:
                if (s5cVar.K == animator) {
                    s5cVar.K = null;
                    return;
                }
                return;
        }
    }
}
