package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vm extends AnimatorListenerAdapter {
    public final byte a;
    public final bn b;

    public vm(bn bnVar, byte b) {
        this.a = b;
        this.b = bnVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bn bnVar = this.b;
        switch (b) {
            case 0:
                bn.e(bnVar);
                bn.f();
                return;
            case 1:
                bn.e(bnVar);
                if (bn.a(bnVar) != null) {
                    bn.a(bnVar).run();
                    bn.d(bnVar);
                    return;
                }
                return;
            default:
                bn.b(bnVar);
                return;
        }
    }
}
