package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ldb extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final ndb c;

    public ldb(ndb ndbVar, boolean z, byte b) {
        this.a = b;
        this.c = ndbVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ndb ndbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    ndbVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    ndbVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        ndb ndbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ndbVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    ndbVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
