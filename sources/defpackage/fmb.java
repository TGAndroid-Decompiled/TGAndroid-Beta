package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fmb extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final hmb c;

    public fmb(hmb hmbVar, boolean z, byte b) {
        this.a = b;
        this.c = hmbVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hmb hmbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    hmbVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    hmbVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        hmb hmbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    hmbVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    hmbVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
