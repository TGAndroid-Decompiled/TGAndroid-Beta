package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class am extends AnimatorListenerAdapter {
    public final byte a;
    public final gm b;

    public am(gm gmVar, byte b) {
        this.a = b;
        this.b = gmVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gm gmVar = this.b;
        switch (b) {
            case 0:
                gm.e(gmVar);
                gm.f();
                return;
            case 1:
                gm.e(gmVar);
                if (gm.a(gmVar) != null) {
                    gm.a(gmVar).run();
                    gm.d(gmVar);
                    return;
                }
                return;
            default:
                gm.b(gmVar);
                return;
        }
    }
}
