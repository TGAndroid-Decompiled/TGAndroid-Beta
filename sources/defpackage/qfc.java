package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qfc extends AnimatorListenerAdapter {
    public final byte a;
    public final ufc b;

    public qfc(ufc ufcVar, byte b) {
        this.a = b;
        this.b = ufcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ufc ufcVar = this.b;
        switch (b) {
            case 0:
                ufcVar.w = 0;
                ufcVar.n.setVisibility(8);
                return;
            case 1:
                ufcVar.w = 0;
                return;
            default:
                ufcVar.J.setVisibility(8);
                return;
        }
    }
}
