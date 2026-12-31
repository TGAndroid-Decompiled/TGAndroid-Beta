package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class q5b extends AnimatorListenerAdapter {
    public final byte a;
    public final r5b b;

    public q5b(r5b r5bVar, byte b) {
        this.a = b;
        this.b = r5bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r5b r5bVar = this.b;
        switch (b) {
            case 0:
                r5bVar.s.setVisibility(8);
                return;
            case 1:
                r5bVar.s.setVisibility(8);
                return;
            default:
                r5bVar.s.setVisibility(8);
                return;
        }
    }
}
