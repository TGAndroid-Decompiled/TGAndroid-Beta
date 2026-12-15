package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v9a extends AnimatorListenerAdapter {
    public final byte a;
    public final x9a b;

    public v9a(x9a x9aVar, byte b) {
        this.a = b;
        this.b = x9aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x9a x9aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                x9aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                x9aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                x9aVar.O = 0.0f;
                x9aVar.J = null;
                x9aVar.N = false;
                x9aVar.d(true, false);
                return;
        }
    }
}
