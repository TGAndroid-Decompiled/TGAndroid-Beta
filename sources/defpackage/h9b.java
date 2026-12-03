package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h9b extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final j9b c;

    public h9b(j9b j9bVar, boolean z, byte b) {
        this.a = b;
        this.c = j9bVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j9b j9bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    j9bVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    j9bVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        j9b j9bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    j9bVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    j9bVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
