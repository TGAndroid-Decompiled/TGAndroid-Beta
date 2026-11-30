package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f3a extends AnimatorListenerAdapter {
    public final byte a;
    public final h3a b;

    public f3a(h3a h3aVar, byte b) {
        this.a = b;
        this.b = h3aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                h3aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                h3aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                h3aVar.O = 0.0f;
                h3aVar.J = null;
                h3aVar.N = false;
                h3aVar.d(true, false);
                return;
        }
    }
}
