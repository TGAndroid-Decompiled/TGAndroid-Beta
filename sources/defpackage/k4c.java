package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k4c extends AnimatorListenerAdapter {
    public final byte a;
    public final o4c b;

    public k4c(o4c o4cVar, byte b) {
        this.a = b;
        this.b = o4cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o4c o4cVar = this.b;
        switch (b) {
            case 0:
                o4cVar.w = 0;
                o4cVar.n.setVisibility(8);
                return;
            case 1:
                o4cVar.w = 0;
                return;
            default:
                o4cVar.G.setVisibility(8);
                return;
        }
    }
}
