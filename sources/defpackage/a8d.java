package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a8d extends AnimatorListenerAdapter {
    public final byte a;
    public final b8d b;

    public a8d(b8d b8dVar, byte b) {
        this.a = b;
        this.b = b8dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b8d b8dVar = this.b;
        switch (b) {
            case 0:
                b8dVar.b.setVisibility(8);
                return;
            default:
                b8dVar.c.setVisibility(8);
                return;
        }
    }
}
