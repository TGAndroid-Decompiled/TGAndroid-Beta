package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class glb extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final ilb c;

    public glb(ilb ilbVar, boolean z, byte b) {
        this.a = b;
        this.c = ilbVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ilb ilbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    ilbVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    ilbVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        ilb ilbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ilbVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    ilbVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
