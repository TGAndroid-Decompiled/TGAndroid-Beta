package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class shb extends AnimatorListenerAdapter {
    public final byte a;
    public final uhb b;

    public shb(uhb uhbVar, byte b) {
        this.a = b;
        this.b = uhbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uhb uhbVar = this.b;
        switch (b) {
            case 0:
                gib gibVar = uhbVar.C0;
                gibVar.Y = 0.0f;
                gibVar.V();
                return;
            default:
                gib gibVar2 = uhbVar.C0;
                gibVar2.X = 0.0f;
                gibVar2.a0 = 0.0f;
                gibVar2.V();
                return;
        }
    }
}
