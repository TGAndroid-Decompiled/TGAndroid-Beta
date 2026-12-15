package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j7c extends AnimatorListenerAdapter {
    public final byte a;
    public final n7c b;

    public j7c(n7c n7cVar, byte b) {
        this.a = b;
        this.b = n7cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n7c n7cVar = this.b;
        switch (b) {
            case 0:
                n7cVar.w = 0;
                n7cVar.n.setVisibility(8);
                return;
            case 1:
                n7cVar.w = 0;
                return;
            default:
                n7cVar.G.setVisibility(8);
                return;
        }
    }
}
