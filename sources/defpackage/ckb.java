package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ckb extends AnimatorListenerAdapter {
    public final byte a;
    public final ekb b;

    public ckb(ekb ekbVar, byte b) {
        this.a = b;
        this.b = ekbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ekb ekbVar = this.b;
        switch (b) {
            case 0:
                qkb qkbVar = ekbVar.m0;
                qkbVar.b0 = 0.0f;
                qkbVar.V();
                return;
            default:
                qkb qkbVar2 = ekbVar.m0;
                qkbVar2.a0 = 0.0f;
                qkbVar2.d0 = 0.0f;
                qkbVar2.V();
                return;
        }
    }
}
