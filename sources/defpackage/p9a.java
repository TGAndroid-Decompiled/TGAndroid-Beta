package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p9a extends AnimatorListenerAdapter {
    public final byte a;
    public final r9a b;

    public p9a(r9a r9aVar, byte b) {
        this.a = b;
        this.b = r9aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r9a r9aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                r9aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                r9aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                r9aVar.O = 0.0f;
                r9aVar.J = null;
                r9aVar.N = false;
                r9aVar.d(true, false);
                return;
        }
    }
}
