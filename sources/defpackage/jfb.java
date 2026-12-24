package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jfb extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final lfb c;

    public jfb(lfb lfbVar, boolean z, byte b) {
        this.a = b;
        this.c = lfbVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lfb lfbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    lfbVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    lfbVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        lfb lfbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    lfbVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    lfbVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
