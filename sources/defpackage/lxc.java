package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lxc extends AnimatorListenerAdapter {
    public final byte a;
    public final nxc b;

    public lxc(nxc nxcVar, byte b) {
        this.a = b;
        this.b = nxcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nxc nxcVar = this.b;
        switch (b) {
            case 0:
                nxcVar.r = 0;
                nxcVar.invalidate();
                return;
            default:
                nxcVar.s = 0;
                nxcVar.invalidate();
                return;
        }
    }
}
