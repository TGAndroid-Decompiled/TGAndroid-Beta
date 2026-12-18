package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a7d extends AnimatorListenerAdapter {
    public final byte a;
    public final b7d b;

    public a7d(b7d b7dVar, byte b) {
        this.a = b;
        this.b = b7dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b7d b7dVar = this.b;
        switch (b) {
            case 0:
                b7dVar.b.setVisibility(8);
                return;
            default:
                b7dVar.c.setVisibility(8);
                return;
        }
    }
}
