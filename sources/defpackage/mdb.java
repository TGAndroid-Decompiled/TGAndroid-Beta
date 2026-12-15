package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mdb extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final odb c;

    public mdb(odb odbVar, boolean z, byte b) {
        this.a = b;
        this.c = odbVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        odb odbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    odbVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    odbVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        odb odbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    odbVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    odbVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
