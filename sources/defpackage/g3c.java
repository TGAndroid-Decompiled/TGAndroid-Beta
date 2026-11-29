package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class g3c extends AnimatorListenerAdapter {
    public final byte a;
    public final o3c b;

    public g3c(o3c o3cVar, byte b) {
        this.a = b;
        this.b = o3cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o3c o3cVar = this.b;
        switch (b) {
            case 0:
                if (o3cVar.b0 == animator) {
                    o3cVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (o3cVar.k0 == animator) {
                    o3cVar.k0 = null;
                }
                o3cVar.b(1.0f);
                return;
            default:
                if (o3cVar.K == animator) {
                    o3cVar.K = null;
                    return;
                }
                return;
        }
    }
}
