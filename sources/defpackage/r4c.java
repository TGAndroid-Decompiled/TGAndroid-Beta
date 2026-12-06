package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class r4c extends AnimatorListenerAdapter {
    public final byte a;
    public final v4c b;

    public r4c(v4c v4cVar, byte b) {
        this.a = b;
        this.b = v4cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v4c v4cVar = this.b;
        switch (b) {
            case 0:
                v4cVar.w = 0;
                v4cVar.n.setVisibility(8);
                return;
            case 1:
                v4cVar.w = 0;
                return;
            default:
                v4cVar.G.setVisibility(8);
                return;
        }
    }
}
