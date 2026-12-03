package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class t4d extends AnimatorListenerAdapter {
    public final byte a;
    public final u4d b;

    public t4d(u4d u4dVar, byte b) {
        this.a = b;
        this.b = u4dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u4d u4dVar = this.b;
        switch (b) {
            case 0:
                u4dVar.E = null;
                return;
            default:
                u4dVar.E = null;
                return;
        }
    }
}
