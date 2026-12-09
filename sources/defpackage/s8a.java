package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s8a extends AnimatorListenerAdapter {
    public final byte a;
    public final u8a b;

    public s8a(u8a u8aVar, byte b) {
        this.a = b;
        this.b = u8aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u8a u8aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                u8aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                u8aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                u8aVar.O = 0.0f;
                u8aVar.J = null;
                u8aVar.N = false;
                u8aVar.d(true, false);
                return;
        }
    }
}
