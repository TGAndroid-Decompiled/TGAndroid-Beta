package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h9d extends AnimatorListenerAdapter {
    public final byte a;
    public final i9d b;

    public h9d(i9d i9dVar, byte b) {
        this.a = b;
        this.b = i9dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i9d i9dVar = this.b;
        switch (b) {
            case 0:
                i9dVar.E = null;
                return;
            default:
                i9dVar.E = null;
                return;
        }
    }
}
