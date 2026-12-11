package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k8c extends AnimatorListenerAdapter {
    public final byte a;
    public final s8c b;

    public k8c(s8c s8cVar, byte b) {
        this.a = b;
        this.b = s8cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s8c s8cVar = this.b;
        switch (b) {
            case 0:
                if (s8cVar.b0 == animator) {
                    s8cVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (s8cVar.k0 == animator) {
                    s8cVar.k0 = null;
                }
                s8cVar.b(1.0f);
                return;
            default:
                if (s8cVar.K == animator) {
                    s8cVar.K = null;
                    return;
                }
                return;
        }
    }
}
