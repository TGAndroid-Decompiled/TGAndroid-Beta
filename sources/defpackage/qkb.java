package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qkb extends AnimatorListenerAdapter {
    public final byte a;
    public final rkb b;

    public qkb(rkb rkbVar, byte b) {
        this.a = b;
        this.b = rkbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rkb rkbVar = this.b;
        switch (b) {
            case 0:
                rkbVar.s.setVisibility(8);
                return;
            case 1:
                rkbVar.s.setVisibility(8);
                return;
            default:
                rkbVar.s.setVisibility(8);
                return;
        }
    }
}
