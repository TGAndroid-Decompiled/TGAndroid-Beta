package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mgc extends AnimatorListenerAdapter {
    public final byte a;
    public final qgc b;

    public mgc(qgc qgcVar, byte b) {
        this.a = b;
        this.b = qgcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qgc qgcVar = this.b;
        switch (b) {
            case 0:
                qgcVar.w = 0;
                qgcVar.n.setVisibility(8);
                return;
            case 1:
                qgcVar.w = 0;
                return;
            default:
                qgcVar.J.setVisibility(8);
                return;
        }
    }
}
