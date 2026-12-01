package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class i5c extends AnimatorListenerAdapter {
    public final byte a;
    public final q5c b;

    public i5c(q5c q5cVar, byte b) {
        this.a = b;
        this.b = q5cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q5c q5cVar = this.b;
        switch (b) {
            case 0:
                if (q5cVar.b0 == animator) {
                    q5cVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (q5cVar.k0 == animator) {
                    q5cVar.k0 = null;
                }
                q5cVar.b(1.0f);
                return;
            default:
                if (q5cVar.K == animator) {
                    q5cVar.K = null;
                    return;
                }
                return;
        }
    }
}
