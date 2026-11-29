package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u5b extends AnimatorListenerAdapter {
    public final byte a;
    public final v5b b;

    public u5b(v5b v5bVar, byte b) {
        this.a = b;
        this.b = v5bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v5b v5bVar = this.b;
        switch (b) {
            case 0:
                v5bVar.s.setVisibility(8);
                return;
            case 1:
                v5bVar.s.setVisibility(8);
                return;
            default:
                v5bVar.s.setVisibility(8);
                return;
        }
    }
}
