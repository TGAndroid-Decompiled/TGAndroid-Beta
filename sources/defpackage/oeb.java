package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oeb extends AnimatorListenerAdapter {
    public final byte a;
    public final qeb b;

    public oeb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                cfb cfbVar = qebVar.s0;
                cfbVar.Y = 0.0f;
                cfbVar.V();
                return;
            default:
                cfb cfbVar2 = qebVar.s0;
                cfbVar2.X = 0.0f;
                cfbVar2.a0 = 0.0f;
                cfbVar2.V();
                return;
        }
    }
}
