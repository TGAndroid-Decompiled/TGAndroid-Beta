package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class r8c extends AnimatorListenerAdapter {
    public final byte a;
    public final z8c b;

    public r8c(z8c z8cVar, byte b) {
        this.a = b;
        this.b = z8cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z8c z8cVar = this.b;
        switch (b) {
            case 0:
                if (z8cVar.b0 == animator) {
                    z8cVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (z8cVar.k0 == animator) {
                    z8cVar.k0 = null;
                }
                z8cVar.b(1.0f);
                return;
            default:
                if (z8cVar.K == animator) {
                    z8cVar.K = null;
                    return;
                }
                return;
        }
    }
}
