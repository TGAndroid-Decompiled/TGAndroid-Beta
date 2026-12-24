package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lad extends AnimatorListenerAdapter {
    public final byte a;
    public final nad b;

    public lad(nad nadVar, byte b) {
        this.a = b;
        this.b = nadVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nad nadVar = this.b;
        switch (b) {
            case 0:
                nadVar.r = 0;
                nadVar.invalidate();
                return;
            default:
                nadVar.s = 0;
                nadVar.invalidate();
                return;
        }
    }
}
