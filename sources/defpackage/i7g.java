package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class i7g extends AnimatorListenerAdapter {
    public final byte a;
    public final j7g b;

    public i7g(j7g j7gVar, byte b) {
        this.a = b;
        this.b = j7gVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j7g j7gVar = this.b;
        switch (b) {
            case 0:
                j7gVar.H = null;
                return;
            default:
                j7gVar.H = null;
                return;
        }
    }
}
