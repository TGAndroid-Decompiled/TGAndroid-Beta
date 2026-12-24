package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class m9d extends AnimatorListenerAdapter {
    public final byte a;
    public final n9d b;

    public m9d(n9d n9dVar, byte b) {
        this.a = b;
        this.b = n9dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n9d n9dVar = this.b;
        switch (b) {
            case 0:
                n9dVar.b.setVisibility(8);
                return;
            default:
                n9dVar.c.setVisibility(8);
                return;
        }
    }
}
