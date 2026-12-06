package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p4c extends AnimatorListenerAdapter {
    public final byte a;
    public final q4c b;

    public p4c(q4c q4cVar, byte b) {
        this.a = b;
        this.b = q4cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q4c q4cVar = this.b;
        switch (b) {
            case 0:
                q4cVar.b.s.setVisibility(8);
                return;
            default:
                q4cVar.b.a.setVisibility(8);
                return;
        }
    }
}
