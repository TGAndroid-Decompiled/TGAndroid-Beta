package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pbb extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final rbb c;

    public pbb(rbb rbbVar, boolean z, byte b) {
        this.a = b;
        this.c = rbbVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rbb rbbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    rbbVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    rbbVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        rbb rbbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    rbbVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    rbbVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
