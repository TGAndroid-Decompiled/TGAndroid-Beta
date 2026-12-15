package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class idb extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final kdb c;

    public idb(kdb kdbVar, boolean z, byte b) {
        this.a = b;
        this.c = kdbVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kdb kdbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    kdbVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    kdbVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        kdb kdbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    kdbVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    kdbVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
