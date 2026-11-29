package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bn extends AnimatorListenerAdapter {
    public final byte a;
    public final hn b;

    public bn(hn hnVar, byte b) {
        this.a = b;
        this.b = hnVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hn hnVar = this.b;
        switch (b) {
            case 0:
                hn.e(hnVar);
                hn.f();
                return;
            case 1:
                hn.e(hnVar);
                if (hn.a(hnVar) != null) {
                    hn.a(hnVar).run();
                    hn.d(hnVar);
                    return;
                }
                return;
            default:
                hn.b(hnVar);
                return;
        }
    }
}
