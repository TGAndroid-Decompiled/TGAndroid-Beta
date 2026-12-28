package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d9a extends AnimatorListenerAdapter {
    public final byte a;
    public final f9a b;

    public d9a(f9a f9aVar, byte b) {
        this.a = b;
        this.b = f9aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f9a f9aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                f9aVar.K = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                f9aVar.K = null;
                return;
            default:
                super.onAnimationEnd(animator);
                f9aVar.P = 0.0f;
                f9aVar.K = null;
                f9aVar.O = false;
                f9aVar.d(true, false);
                return;
        }
    }
}
