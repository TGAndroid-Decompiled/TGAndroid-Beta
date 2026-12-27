package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s8a extends AnimatorListenerAdapter {
    public final byte a;
    public final y8a b;

    public s8a(y8a y8aVar, byte b) {
        this.a = b;
        this.b = y8aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y8a y8aVar = this.b;
        switch (b) {
            case 0:
                y8aVar.b0 = null;
                return;
            case 1:
                y8aVar.Y = null;
                return;
            default:
                y8aVar.s0 = null;
                return;
        }
    }
}
