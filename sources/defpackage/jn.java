package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jn extends AnimatorListenerAdapter {
    public final byte a;
    public final pn b;

    public jn(pn pnVar, byte b) {
        this.a = b;
        this.b = pnVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pn pnVar = this.b;
        switch (b) {
            case 0:
                pn.e(pnVar);
                pn.f();
                return;
            case 1:
                pn.e(pnVar);
                if (pn.a(pnVar) != null) {
                    pn.a(pnVar).run();
                    pn.d(pnVar);
                    return;
                }
                return;
            default:
                pn.b(pnVar);
                return;
        }
    }
}
