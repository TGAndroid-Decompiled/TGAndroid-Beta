package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class m4a extends AnimatorListenerAdapter {
    public final byte a;
    public final o4a b;

    public m4a(o4a o4aVar, byte b) {
        this.a = b;
        this.b = o4aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o4a o4aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                o4aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                o4aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                o4aVar.O = 0.0f;
                o4aVar.J = null;
                o4aVar.N = false;
                o4aVar.d(true, false);
                return;
        }
    }
}
