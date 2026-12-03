package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class e6a extends AnimatorListenerAdapter {
    public final byte a;
    public final g6a b;

    public e6a(g6a g6aVar, byte b) {
        this.a = b;
        this.b = g6aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g6a g6aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                g6aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                g6aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                g6aVar.O = 0.0f;
                g6aVar.J = null;
                g6aVar.N = false;
                g6aVar.d(true, false);
                return;
        }
    }
}
