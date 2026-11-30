package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u0c extends AnimatorListenerAdapter {
    public final byte a;
    public final y0c b;

    public u0c(y0c y0cVar, byte b) {
        this.a = b;
        this.b = y0cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y0c y0cVar = this.b;
        switch (b) {
            case 0:
                y0cVar.w = 0;
                y0cVar.n.setVisibility(8);
                return;
            case 1:
                y0cVar.w = 0;
                return;
            default:
                y0cVar.G.setVisibility(8);
                return;
        }
    }
}
