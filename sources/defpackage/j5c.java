package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j5c extends AnimatorListenerAdapter {
    public final byte a;
    public final k5c b;

    public j5c(k5c k5cVar, byte b) {
        this.a = b;
        this.b = k5cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k5c k5cVar = this.b;
        switch (b) {
            case 0:
                k5cVar.b.s.setVisibility(8);
                return;
            default:
                k5cVar.b.a.setVisibility(8);
                return;
        }
    }
}
