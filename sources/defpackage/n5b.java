package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n5b extends AnimatorListenerAdapter {
    public final byte a;
    public final o5b b;

    public n5b(o5b o5bVar, byte b) {
        this.a = b;
        this.b = o5bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o5b o5bVar = this.b;
        switch (b) {
            case 0:
                o5bVar.s.setVisibility(8);
                return;
            case 1:
                o5bVar.s.setVisibility(8);
                return;
            default:
                o5bVar.s.setVisibility(8);
                return;
        }
    }
}
