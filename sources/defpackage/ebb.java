package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ebb extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final gbb c;

    public ebb(gbb gbbVar, boolean z, byte b) {
        this.a = b;
        this.c = gbbVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gbb gbbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    gbbVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    gbbVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        gbb gbbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    gbbVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    gbbVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
