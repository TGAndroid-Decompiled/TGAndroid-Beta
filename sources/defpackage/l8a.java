package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l8a extends AnimatorListenerAdapter {
    public final byte a;
    public final n8a b;

    public l8a(n8a n8aVar, byte b) {
        this.a = b;
        this.b = n8aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n8a n8aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                n8aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                n8aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                n8aVar.O = 0.0f;
                n8aVar.J = null;
                n8aVar.N = false;
                n8aVar.d(true, false);
                return;
        }
    }
}
