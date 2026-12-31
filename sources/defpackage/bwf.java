package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bwf extends AnimatorListenerAdapter {
    public final byte a;
    public final dwf b;

    public bwf(dwf dwfVar, byte b) {
        this.a = b;
        this.b = dwfVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dwf dwfVar = this.b;
        switch (b) {
            case 0:
                dwfVar.r = 0;
                dwfVar.invalidate();
                return;
            default:
                dwfVar.s = 0;
                dwfVar.invalidate();
                return;
        }
    }
}
