package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vbb extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final xbb c;

    public vbb(xbb xbbVar, boolean z, byte b) {
        this.a = b;
        this.c = xbbVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xbb xbbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    xbbVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    xbbVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        xbb xbbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    xbbVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    xbbVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
