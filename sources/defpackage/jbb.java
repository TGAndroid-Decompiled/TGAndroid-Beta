package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jbb extends AnimatorListenerAdapter {
    public final byte a;
    public final kbb b;

    public jbb(kbb kbbVar, byte b) {
        this.a = b;
        this.b = kbbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kbb kbbVar = this.b;
        switch (b) {
            case 0:
                kbbVar.s.setVisibility(8);
                return;
            case 1:
                kbbVar.s.setVisibility(8);
                return;
            default:
                kbbVar.s.setVisibility(8);
                return;
        }
    }
}
