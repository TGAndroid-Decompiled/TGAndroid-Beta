package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class r7c extends AnimatorListenerAdapter {
    public final byte a;
    public final z7c b;

    public r7c(z7c z7cVar, byte b) {
        this.a = b;
        this.b = z7cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z7c z7cVar = this.b;
        switch (b) {
            case 0:
                if (z7cVar.b0 == animator) {
                    z7cVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (z7cVar.k0 == animator) {
                    z7cVar.k0 = null;
                }
                z7cVar.b(1.0f);
                return;
            default:
                if (z7cVar.K == animator) {
                    z7cVar.K = null;
                    return;
                }
                return;
        }
    }
}
