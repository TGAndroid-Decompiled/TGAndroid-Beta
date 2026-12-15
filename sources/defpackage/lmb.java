package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lmb extends AnimatorListenerAdapter {
    public final byte a;
    public final bmb b;

    public lmb(bmb bmbVar, byte b) {
        this.a = b;
        this.b = bmbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bmb bmbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                smb smbVar = bmbVar.b;
                pn9 pn9Var = smbVar.u1;
                if (pn9Var != null) {
                    pn9Var.b();
                    smbVar.w.removeView(smbVar.u1);
                }
                smbVar.u1 = null;
                smbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                pn9 pn9Var2 = bmbVar.b.u1;
                if (pn9Var2 != null) {
                    pn9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
