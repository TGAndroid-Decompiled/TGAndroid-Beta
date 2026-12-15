package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qxc extends AnimatorListenerAdapter {
    public final byte a;
    public final sxc b;

    public qxc(sxc sxcVar, byte b) {
        this.a = b;
        this.b = sxcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sxc sxcVar = this.b;
        switch (b) {
            case 0:
                sxcVar.r = 0;
                sxcVar.invalidate();
                return;
            default:
                sxcVar.s = 0;
                sxcVar.invalidate();
                return;
        }
    }
}
