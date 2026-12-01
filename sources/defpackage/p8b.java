package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p8b extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final r8b c;

    public p8b(r8b r8bVar, boolean z, byte b) {
        this.a = b;
        this.c = r8bVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r8b r8bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    r8bVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    r8bVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        r8b r8bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    r8bVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    r8bVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
