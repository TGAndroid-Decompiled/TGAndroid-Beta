package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gjb extends AnimatorListenerAdapter {
    public final byte a;
    public final ijb b;

    public gjb(ijb ijbVar, byte b) {
        this.a = b;
        this.b = ijbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ijb ijbVar = this.b;
        switch (b) {
            case 0:
                ujb ujbVar = ijbVar.C0;
                ujbVar.Y = 0.0f;
                ujbVar.V();
                return;
            default:
                ujb ujbVar2 = ijbVar.C0;
                ujbVar2.X = 0.0f;
                ujbVar2.a0 = 0.0f;
                ujbVar2.V();
                return;
        }
    }
}
