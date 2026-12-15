package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h7c extends AnimatorListenerAdapter {
    public final byte a;
    public final l7c b;

    public h7c(l7c l7cVar, byte b) {
        this.a = b;
        this.b = l7cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l7c l7cVar = this.b;
        switch (b) {
            case 0:
                l7cVar.w = 0;
                l7cVar.n.setVisibility(8);
                return;
            case 1:
                l7cVar.w = 0;
                return;
            default:
                l7cVar.G.setVisibility(8);
                return;
        }
    }
}
