package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bve extends AnimatorListenerAdapter {
    public final byte a;
    public final eve b;

    public bve(eve eveVar, byte b) {
        this.a = b;
        this.b = eveVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eve eveVar = this.b;
        switch (b) {
            case 0:
                eveVar.w = 0;
                eveVar.n.setVisibility(8);
                return;
            case 1:
                eveVar.w = 0;
                return;
            default:
                eveVar.J.setVisibility(8);
                return;
        }
    }
}
