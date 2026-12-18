package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l7a extends AnimatorListenerAdapter {
    public final byte a;
    public final r7a b;

    public l7a(r7a r7aVar, byte b) {
        this.a = b;
        this.b = r7aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r7a r7aVar = this.b;
        switch (b) {
            case 0:
                r7aVar.b0 = null;
                return;
            case 1:
                r7aVar.Y = null;
                return;
            default:
                r7aVar.s0 = null;
                return;
        }
    }
}
