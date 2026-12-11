package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gkb extends AnimatorListenerAdapter {
    public final byte a;
    public final ikb b;

    public gkb(ikb ikbVar, byte b) {
        this.a = b;
        this.b = ikbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ikb ikbVar = this.b;
        switch (b) {
            case 0:
                ukb ukbVar = ikbVar.i0;
                ukbVar.Y = 0.0f;
                ukbVar.V();
                return;
            default:
                ukb ukbVar2 = ikbVar.i0;
                ukbVar2.X = 0.0f;
                ukbVar2.a0 = 0.0f;
                ukbVar2.V();
                return;
        }
    }
}
