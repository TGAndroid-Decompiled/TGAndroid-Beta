package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qvb extends AnimatorListenerAdapter {
    public final byte a;
    public final svb b;

    public qvb(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                ewb ewbVar = svbVar.m0;
                ewbVar.b0 = 0.0f;
                ewbVar.V();
                return;
            default:
                ewb ewbVar2 = svbVar.m0;
                ewbVar2.a0 = 0.0f;
                ewbVar2.d0 = 0.0f;
                ewbVar2.V();
                return;
        }
    }
}
