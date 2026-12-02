package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class im extends AnimatorListenerAdapter {
    public final byte a;
    public final om b;

    public im(om omVar, byte b) {
        this.a = b;
        this.b = omVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        om omVar = this.b;
        switch (b) {
            case 0:
                om.e(omVar);
                om.f();
                return;
            case 1:
                om.e(omVar);
                if (om.a(omVar) != null) {
                    om.a(omVar).run();
                    om.d(omVar);
                    return;
                }
                return;
            default:
                om.b(omVar);
                return;
        }
    }
}
