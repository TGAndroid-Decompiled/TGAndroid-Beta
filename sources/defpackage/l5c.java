package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l5c extends AnimatorListenerAdapter {
    public final byte a;
    public final p5c b;

    public l5c(p5c p5cVar, byte b) {
        this.a = b;
        this.b = p5cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p5c p5cVar = this.b;
        switch (b) {
            case 0:
                p5cVar.w = 0;
                p5cVar.n.setVisibility(8);
                return;
            case 1:
                p5cVar.w = 0;
                return;
            default:
                p5cVar.G.setVisibility(8);
                return;
        }
    }
}
