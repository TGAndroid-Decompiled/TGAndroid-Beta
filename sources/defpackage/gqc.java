package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gqc extends AnimatorListenerAdapter {
    public final byte a;
    public final hqc b;

    public gqc(hqc hqcVar, byte b) {
        this.a = b;
        this.b = hqcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hqc hqcVar = this.b;
        switch (b) {
            case 0:
                hqcVar.b.setVisibility(8);
                return;
            default:
                hqcVar.c.setVisibility(8);
                return;
        }
    }
}
