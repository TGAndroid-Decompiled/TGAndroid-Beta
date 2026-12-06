package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class om extends AnimatorListenerAdapter {
    public final byte a;
    public final um b;

    public om(um umVar, byte b) {
        this.a = b;
        this.b = umVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        um umVar = this.b;
        switch (b) {
            case 0:
                um.e(umVar);
                um.f();
                return;
            case 1:
                um.e(umVar);
                if (um.a(umVar) != null) {
                    um.a(umVar).run();
                    um.d(umVar);
                    return;
                }
                return;
            default:
                um.b(umVar);
                return;
        }
    }
}
