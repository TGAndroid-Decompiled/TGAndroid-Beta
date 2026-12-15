package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class slb extends AnimatorListenerAdapter {
    public final byte a;
    public final ulb b;

    public slb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                gmb gmbVar = ulbVar.j0;
                gmbVar.Y = 0.0f;
                gmbVar.V();
                return;
            default:
                gmb gmbVar2 = ulbVar.j0;
                gmbVar2.X = 0.0f;
                gmbVar2.a0 = 0.0f;
                gmbVar2.V();
                return;
        }
    }
}
