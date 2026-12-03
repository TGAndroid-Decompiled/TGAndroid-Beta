package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jm extends AnimatorListenerAdapter {
    public final byte a;
    public final pm b;

    public jm(pm pmVar, byte b) {
        this.a = b;
        this.b = pmVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pm pmVar = this.b;
        switch (b) {
            case 0:
                pm.e(pmVar);
                pm.f();
                return;
            case 1:
                pm.e(pmVar);
                if (pm.a(pmVar) != null) {
                    pm.a(pmVar).run();
                    pm.d(pmVar);
                    return;
                }
                return;
            default:
                pm.b(pmVar);
                return;
        }
    }
}
