package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class r8b extends AnimatorListenerAdapter {
    public final byte a;
    public final s8b b;

    public r8b(s8b s8bVar, byte b) {
        this.a = b;
        this.b = s8bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s8b s8bVar = this.b;
        switch (b) {
            case 0:
                s8bVar.s.setVisibility(8);
                return;
            case 1:
                s8bVar.s.setVisibility(8);
                return;
            default:
                s8bVar.s.setVisibility(8);
                return;
        }
    }
}
