package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class o8b extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final q8b c;

    public o8b(q8b q8bVar, boolean z, byte b) {
        this.a = b;
        this.c = q8bVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q8b q8bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    q8bVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    q8bVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        q8b q8bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    q8bVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    q8bVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
