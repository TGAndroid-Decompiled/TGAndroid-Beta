package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nzb extends AnimatorListenerAdapter {
    public final byte a;
    public final rzb b;

    public nzb(rzb rzbVar, byte b) {
        this.a = b;
        this.b = rzbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rzb rzbVar = this.b;
        switch (b) {
            case 0:
                rzbVar.w = 0;
                rzbVar.n.setVisibility(8);
                return;
            case 1:
                rzbVar.w = 0;
                return;
            default:
                rzbVar.G.setVisibility(8);
                return;
        }
    }
}
