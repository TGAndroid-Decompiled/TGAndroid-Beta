package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n7a extends AnimatorListenerAdapter {
    public final byte a;
    public final p7a b;

    public n7a(p7a p7aVar, byte b) {
        this.a = b;
        this.b = p7aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p7a p7aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                p7aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                p7aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                p7aVar.O = 0.0f;
                p7aVar.J = null;
                p7aVar.N = false;
                p7aVar.d(true, false);
                return;
        }
    }
}
