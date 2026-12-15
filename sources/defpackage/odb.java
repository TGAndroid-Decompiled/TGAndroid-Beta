package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class odb extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final qdb c;

    public odb(qdb qdbVar, boolean z, byte b) {
        this.a = b;
        this.c = qdbVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qdb qdbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    qdbVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    qdbVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        qdb qdbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    qdbVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    qdbVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
