package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pjb extends AnimatorListenerAdapter {
    public final byte a;
    public final rjb b;

    public pjb(rjb rjbVar, byte b) {
        this.a = b;
        this.b = rjbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rjb rjbVar = this.b;
        switch (b) {
            case 0:
                dkb dkbVar = rjbVar.i0;
                dkbVar.Y = 0.0f;
                dkbVar.V();
                return;
            default:
                dkb dkbVar2 = rjbVar.i0;
                dkbVar2.X = 0.0f;
                dkbVar2.a0 = 0.0f;
                dkbVar2.V();
                return;
        }
    }
}
