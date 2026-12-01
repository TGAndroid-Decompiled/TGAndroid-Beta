package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l8b extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final n8b c;

    public l8b(n8b n8bVar, boolean z, byte b) {
        this.a = b;
        this.c = n8bVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n8b n8bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    n8bVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    n8bVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        n8b n8bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    n8bVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    n8bVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
