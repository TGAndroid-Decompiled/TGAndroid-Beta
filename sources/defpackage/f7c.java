package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f7c extends AnimatorListenerAdapter {
    public final byte a;
    public final j7c b;

    public f7c(j7c j7cVar, byte b) {
        this.a = b;
        this.b = j7cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j7c j7cVar = this.b;
        switch (b) {
            case 0:
                j7cVar.w = 0;
                j7cVar.n.setVisibility(8);
                return;
            case 1:
                j7cVar.w = 0;
                return;
            default:
                j7cVar.G.setVisibility(8);
                return;
        }
    }
}
