package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oxc extends AnimatorListenerAdapter {
    public final byte a;
    public final qxc b;

    public oxc(qxc qxcVar, byte b) {
        this.a = b;
        this.b = qxcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qxc qxcVar = this.b;
        switch (b) {
            case 0:
                qxcVar.r = 0;
                qxcVar.invalidate();
                return;
            default:
                qxcVar.s = 0;
                qxcVar.invalidate();
                return;
        }
    }
}
