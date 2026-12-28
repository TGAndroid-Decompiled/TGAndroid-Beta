package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ase extends AnimatorListenerAdapter {
    public final byte a;
    public final dse b;

    public ase(dse dseVar, byte b) {
        this.a = b;
        this.b = dseVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dse dseVar = this.b;
        switch (b) {
            case 0:
                dseVar.w = 0;
                dseVar.n.setVisibility(8);
                return;
            case 1:
                dseVar.w = 0;
                return;
            default:
                dseVar.J.setVisibility(8);
                return;
        }
    }
}
