package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f5c extends AnimatorListenerAdapter {
    public final byte a;
    public final n5c b;

    public f5c(n5c n5cVar, byte b) {
        this.a = b;
        this.b = n5cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n5c n5cVar = this.b;
        switch (b) {
            case 0:
                if (n5cVar.b0 == animator) {
                    n5cVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (n5cVar.k0 == animator) {
                    n5cVar.k0 = null;
                }
                n5cVar.b(1.0f);
                return;
            default:
                if (n5cVar.K == animator) {
                    n5cVar.K = null;
                    return;
                }
                return;
        }
    }
}
