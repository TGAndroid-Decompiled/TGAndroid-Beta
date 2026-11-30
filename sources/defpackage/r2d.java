package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class r2d extends AnimatorListenerAdapter {
    public final byte a;
    public final s2d b;

    public r2d(s2d s2dVar, byte b) {
        this.a = b;
        this.b = s2dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s2d s2dVar = this.b;
        switch (b) {
            case 0:
                s2dVar.E = null;
                return;
            default:
                s2dVar.E = null;
                return;
        }
    }
}
