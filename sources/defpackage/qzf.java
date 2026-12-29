package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qzf extends AnimatorListenerAdapter {
    public final byte a;
    public final rzf b;

    public qzf(rzf rzfVar, byte b) {
        this.a = b;
        this.b = rzfVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rzf rzfVar = this.b;
        switch (b) {
            case 0:
                rzfVar.H = null;
                return;
            default:
                rzfVar.H = null;
                return;
        }
    }
}
