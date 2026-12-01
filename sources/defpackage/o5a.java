package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class o5a extends AnimatorListenerAdapter {
    public final byte a;
    public final q5a b;

    public o5a(q5a q5aVar, byte b) {
        this.a = b;
        this.b = q5aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q5a q5aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                q5aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                q5aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                q5aVar.O = 0.0f;
                q5aVar.J = null;
                q5aVar.N = false;
                q5aVar.d(true, false);
                return;
        }
    }
}
