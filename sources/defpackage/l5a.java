package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l5a extends AnimatorListenerAdapter {
    public final byte a;
    public final n5a b;

    public l5a(n5a n5aVar, byte b) {
        this.a = b;
        this.b = n5aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n5a n5aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                n5aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                n5aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                n5aVar.O = 0.0f;
                n5aVar.J = null;
                n5aVar.N = false;
                n5aVar.d(true, false);
                return;
        }
    }
}
