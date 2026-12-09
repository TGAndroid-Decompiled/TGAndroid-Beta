package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lkb extends AnimatorListenerAdapter {
    public final byte a;
    public final nkb b;

    public lkb(nkb nkbVar, byte b) {
        this.a = b;
        this.b = nkbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nkb nkbVar = this.b;
        switch (b) {
            case 0:
                zkb zkbVar = nkbVar.i0;
                zkbVar.Y = 0.0f;
                zkbVar.V();
                return;
            default:
                zkb zkbVar2 = nkbVar.i0;
                zkbVar2.X = 0.0f;
                zkbVar2.a0 = 0.0f;
                zkbVar2.V();
                return;
        }
    }
}
