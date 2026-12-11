package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f5c extends AnimatorListenerAdapter {
    public final byte a;
    public final j5c b;

    public f5c(j5c j5cVar, byte b) {
        this.a = b;
        this.b = j5cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j5c j5cVar = this.b;
        switch (b) {
            case 0:
                j5cVar.w = 0;
                j5cVar.n.setVisibility(8);
                return;
            case 1:
                j5cVar.w = 0;
                return;
            default:
                j5cVar.G.setVisibility(8);
                return;
        }
    }
}
