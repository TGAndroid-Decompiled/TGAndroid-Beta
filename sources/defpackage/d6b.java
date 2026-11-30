package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d6b extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final f6b c;

    public d6b(f6b f6bVar, boolean z, byte b) {
        this.a = b;
        this.c = f6bVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f6b f6bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    f6bVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    f6bVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        f6b f6bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    f6bVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    f6bVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
