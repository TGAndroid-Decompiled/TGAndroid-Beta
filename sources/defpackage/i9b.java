package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class i9b extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final k9b c;

    public i9b(k9b k9bVar, boolean z, byte b) {
        this.a = b;
        this.c = k9bVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k9b k9bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    k9bVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    k9bVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        k9b k9bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    k9bVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    k9bVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
