package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oab extends AnimatorListenerAdapter {
    public final byte a;
    public final pab b;

    public oab(pab pabVar, byte b) {
        this.a = b;
        this.b = pabVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pab pabVar = this.b;
        switch (b) {
            case 0:
                pabVar.s.setVisibility(8);
                return;
            case 1:
                pabVar.s.setVisibility(8);
                return;
            default:
                pabVar.s.setVisibility(8);
                return;
        }
    }
}
