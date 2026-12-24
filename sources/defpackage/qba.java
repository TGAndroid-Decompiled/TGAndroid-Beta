package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qba extends AnimatorListenerAdapter {
    public final byte a;
    public final sba b;

    public qba(sba sbaVar, byte b) {
        this.a = b;
        this.b = sbaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sba sbaVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                sbaVar.H = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                sbaVar.H = null;
                return;
            default:
                super.onAnimationEnd(animator);
                sbaVar.M = 0.0f;
                sbaVar.H = null;
                sbaVar.L = false;
                sbaVar.d(true, false);
                return;
        }
    }
}
