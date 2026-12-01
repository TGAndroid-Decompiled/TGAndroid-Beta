package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p5a extends AnimatorListenerAdapter {
    public final byte a;
    public final r5a b;

    public p5a(r5a r5aVar, byte b) {
        this.a = b;
        this.b = r5aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r5a r5aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                r5aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                r5aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                r5aVar.O = 0.0f;
                r5aVar.J = null;
                r5aVar.N = false;
                r5aVar.d(true, false);
                return;
        }
    }
}
