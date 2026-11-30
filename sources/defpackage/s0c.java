package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s0c extends AnimatorListenerAdapter {
    public final byte a;
    public final t0c b;

    public s0c(t0c t0cVar, byte b) {
        this.a = b;
        this.b = t0cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t0c t0cVar = this.b;
        switch (b) {
            case 0:
                t0cVar.b.s.setVisibility(8);
                return;
            default:
                t0cVar.b.a.setVisibility(8);
                return;
        }
    }
}
