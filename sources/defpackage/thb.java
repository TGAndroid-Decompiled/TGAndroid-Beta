package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class thb extends AnimatorListenerAdapter {
    public final byte a;
    public final vhb b;

    public thb(vhb vhbVar, byte b) {
        this.a = b;
        this.b = vhbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vhb vhbVar = this.b;
        switch (b) {
            case 0:
                hib hibVar = vhbVar.C0;
                hibVar.Y = 0.0f;
                hibVar.V();
                return;
            default:
                hib hibVar2 = vhbVar.C0;
                hibVar2.X = 0.0f;
                hibVar2.a0 = 0.0f;
                hibVar2.V();
                return;
        }
    }
}
