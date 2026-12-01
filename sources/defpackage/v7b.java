package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v7b extends AnimatorListenerAdapter {
    public final byte a;
    public final w7b b;

    public v7b(w7b w7bVar, byte b) {
        this.a = b;
        this.b = w7bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w7b w7bVar = this.b;
        switch (b) {
            case 0:
                w7bVar.s.setVisibility(8);
                return;
            case 1:
                w7bVar.s.setVisibility(8);
                return;
            default:
                w7bVar.s.setVisibility(8);
                return;
        }
    }
}
