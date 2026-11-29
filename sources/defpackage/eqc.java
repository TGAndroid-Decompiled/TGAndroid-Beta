package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class eqc extends AnimatorListenerAdapter {
    public final byte a;
    public final gqc b;

    public eqc(gqc gqcVar, byte b) {
        this.a = b;
        this.b = gqcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gqc gqcVar = this.b;
        switch (b) {
            case 0:
                gqcVar.r = 0;
                gqcVar.invalidate();
                return;
            default:
                gqcVar.s = 0;
                gqcVar.invalidate();
                return;
        }
    }
}
