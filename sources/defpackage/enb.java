package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class enb extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final gnb c;

    public enb(gnb gnbVar, boolean z, byte b) {
        this.a = b;
        this.c = gnbVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gnb gnbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    gnbVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    gnbVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        gnb gnbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    gnbVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    gnbVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
