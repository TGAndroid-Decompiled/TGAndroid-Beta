package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f7c extends AnimatorListenerAdapter {
    public final byte a;
    public final g7c b;

    public f7c(g7c g7cVar, byte b) {
        this.a = b;
        this.b = g7cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g7c g7cVar = this.b;
        switch (b) {
            case 0:
                g7cVar.b.s.setVisibility(8);
                return;
            default:
                g7cVar.b.a.setVisibility(8);
                return;
        }
    }
}
