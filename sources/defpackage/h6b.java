package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h6b extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final j6b c;

    public h6b(j6b j6bVar, boolean z, byte b) {
        this.a = b;
        this.c = j6bVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j6b j6bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    j6bVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    j6bVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        j6b j6bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    j6bVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    j6bVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
