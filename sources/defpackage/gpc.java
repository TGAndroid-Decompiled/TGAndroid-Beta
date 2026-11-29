package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gpc extends AnimatorListenerAdapter {
    public final byte a;
    public final hpc b;

    public gpc(hpc hpcVar, byte b) {
        this.a = b;
        this.b = hpcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hpc hpcVar = this.b;
        switch (b) {
            case 0:
                hpcVar.b.setVisibility(8);
                return;
            default:
                hpcVar.c.setVisibility(8);
                return;
        }
    }
}
