package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class un extends AnimatorListenerAdapter {
    public final byte a;
    public final ao b;

    public un(ao aoVar, byte b) {
        this.a = b;
        this.b = aoVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ao aoVar = this.b;
        switch (b) {
            case 0:
                ao.e(aoVar);
                ao.f();
                return;
            case 1:
                ao.e(aoVar);
                if (ao.a(aoVar) != null) {
                    ao.a(aoVar).run();
                    ao.d(aoVar);
                    return;
                }
                return;
            default:
                ao.b(aoVar);
                return;
        }
    }
}
