package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vab extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final xab c;

    public vab(xab xabVar, boolean z, byte b) {
        this.a = b;
        this.c = xabVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xab xabVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    xabVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    xabVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        xab xabVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    xabVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    xabVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
