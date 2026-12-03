package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s8b extends AnimatorListenerAdapter {
    public final byte a;
    public final t8b b;

    public s8b(t8b t8bVar, byte b) {
        this.a = b;
        this.b = t8bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t8b t8bVar = this.b;
        switch (b) {
            case 0:
                t8bVar.s.setVisibility(8);
                return;
            case 1:
                t8bVar.s.setVisibility(8);
                return;
            default:
                t8bVar.s.setVisibility(8);
                return;
        }
    }
}
