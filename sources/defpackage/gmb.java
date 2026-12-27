package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gmb extends AnimatorListenerAdapter {
    public final byte a;
    public final hmb b;

    public gmb(hmb hmbVar, byte b) {
        this.a = b;
        this.b = hmbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hmb hmbVar = this.b;
        switch (b) {
            case 0:
                hmbVar.s.setVisibility(8);
                return;
            case 1:
                hmbVar.s.setVisibility(8);
                return;
            default:
                hmbVar.s.setVisibility(8);
                return;
        }
    }
}
