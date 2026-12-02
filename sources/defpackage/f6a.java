package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f6a extends AnimatorListenerAdapter {
    public final byte a;
    public final h6a b;

    public f6a(h6a h6aVar, byte b) {
        this.a = b;
        this.b = h6aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h6a h6aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                h6aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                h6aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                h6aVar.O = 0.0f;
                h6aVar.J = null;
                h6aVar.N = false;
                h6aVar.d(true, false);
                return;
        }
    }
}
