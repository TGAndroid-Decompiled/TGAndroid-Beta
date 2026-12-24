package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nmb extends AnimatorListenerAdapter {
    public final byte a;
    public final omb b;

    public nmb(omb ombVar, byte b) {
        this.a = b;
        this.b = ombVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        omb ombVar = this.b;
        switch (b) {
            case 0:
                ombVar.s.setVisibility(8);
                return;
            case 1:
                ombVar.s.setVisibility(8);
                return;
            default:
                ombVar.s.setVisibility(8);
                return;
        }
    }
}
