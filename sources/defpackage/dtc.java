package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dtc extends AnimatorListenerAdapter {
    public final byte a;
    public final ftc b;

    public dtc(ftc ftcVar, byte b) {
        this.a = b;
        this.b = ftcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ftc ftcVar = this.b;
        switch (b) {
            case 0:
                ftcVar.r = 0;
                ftcVar.invalidate();
                return;
            default:
                ftcVar.s = 0;
                ftcVar.invalidate();
                return;
        }
    }
}
