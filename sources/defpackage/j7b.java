package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j7b extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final l7b c;

    public j7b(l7b l7bVar, boolean z, byte b) {
        this.a = b;
        this.c = l7bVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l7b l7bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    l7bVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    l7bVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        l7b l7bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    l7bVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    l7bVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
