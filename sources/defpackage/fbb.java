package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fbb extends AnimatorListenerAdapter {
    public final byte a;
    public final gbb b;

    public fbb(gbb gbbVar, byte b) {
        this.a = b;
        this.b = gbbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gbb gbbVar = this.b;
        switch (b) {
            case 0:
                gbbVar.s.setVisibility(8);
                return;
            case 1:
                gbbVar.s.setVisibility(8);
                return;
            default:
                gbbVar.s.setVisibility(8);
                return;
        }
    }
}
