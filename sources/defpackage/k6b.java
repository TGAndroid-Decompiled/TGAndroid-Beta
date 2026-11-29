package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k6b extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final m6b c;

    public k6b(m6b m6bVar, boolean z, byte b) {
        this.a = b;
        this.c = m6bVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m6b m6bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    m6bVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    m6bVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        m6b m6bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    m6bVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    m6bVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
