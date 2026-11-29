package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class efb extends AnimatorListenerAdapter {
    public final byte a;
    public final ueb b;

    public efb(ueb uebVar, byte b) {
        this.a = b;
        this.b = uebVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ueb uebVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                lfb lfbVar = uebVar.b;
                d9b d9bVar = lfbVar.u1;
                if (d9bVar != null) {
                    d9bVar.b();
                    lfbVar.w.removeView(lfbVar.u1);
                }
                lfbVar.u1 = null;
                lfbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                d9b d9bVar2 = uebVar.b.u1;
                if (d9bVar2 != null) {
                    d9bVar2.a(true);
                    return;
                }
                return;
        }
    }
}
