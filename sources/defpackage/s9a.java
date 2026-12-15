package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s9a extends AnimatorListenerAdapter {
    public final byte a;
    public final u9a b;

    public s9a(u9a u9aVar, byte b) {
        this.a = b;
        this.b = u9aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u9a u9aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                u9aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                u9aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                u9aVar.O = 0.0f;
                u9aVar.J = null;
                u9aVar.N = false;
                u9aVar.d(true, false);
                return;
        }
    }
}
