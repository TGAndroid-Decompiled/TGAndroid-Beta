package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n3a extends AnimatorListenerAdapter {
    public final byte a;
    public final p3a b;

    public n3a(p3a p3aVar, byte b) {
        this.a = b;
        this.b = p3aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p3a p3aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                p3aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                p3aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                p3aVar.O = 0.0f;
                p3aVar.J = null;
                p3aVar.N = false;
                p3aVar.d(true, false);
                return;
        }
    }
}
