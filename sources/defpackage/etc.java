package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class etc extends AnimatorListenerAdapter {
    public final byte a;
    public final gtc b;

    public etc(gtc gtcVar, byte b) {
        this.a = b;
        this.b = gtcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gtc gtcVar = this.b;
        switch (b) {
            case 0:
                gtcVar.r = 0;
                gtcVar.invalidate();
                return;
            default:
                gtcVar.s = 0;
                gtcVar.invalidate();
                return;
        }
    }
}
