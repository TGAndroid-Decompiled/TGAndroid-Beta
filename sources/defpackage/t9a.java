package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class t9a extends AnimatorListenerAdapter {
    public final byte a;
    public final v9a b;

    public t9a(v9a v9aVar, byte b) {
        this.a = b;
        this.b = v9aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v9a v9aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                v9aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                v9aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                v9aVar.O = 0.0f;
                v9aVar.J = null;
                v9aVar.N = false;
                v9aVar.d(true, false);
                return;
        }
    }
}
