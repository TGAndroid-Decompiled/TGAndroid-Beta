package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ofc extends AnimatorListenerAdapter {
    public final byte a;
    public final pfc b;

    public ofc(pfc pfcVar, byte b) {
        this.a = b;
        this.b = pfcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pfc pfcVar = this.b;
        switch (b) {
            case 0:
                pfcVar.b.s.setVisibility(8);
                return;
            default:
                pfcVar.b.a.setVisibility(8);
                return;
        }
    }
}
