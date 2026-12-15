package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dxc extends AnimatorListenerAdapter {
    public final byte a;
    public final fxc b;

    public dxc(fxc fxcVar, byte b) {
        this.a = b;
        this.b = fxcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fxc fxcVar = this.b;
        switch (b) {
            case 0:
                fxcVar.r = 0;
                fxcVar.invalidate();
                return;
            default:
                fxcVar.s = 0;
                fxcVar.invalidate();
                return;
        }
    }
}
