package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ghb extends AnimatorListenerAdapter {
    public final byte a;
    public final wgb b;

    public ghb(wgb wgbVar, byte b) {
        this.a = b;
        this.b = wgbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wgb wgbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                nhb nhbVar = wgbVar.b;
                mj9 mj9Var = nhbVar.u1;
                if (mj9Var != null) {
                    mj9Var.b();
                    nhbVar.w.removeView(nhbVar.u1);
                }
                nhbVar.u1 = null;
                nhbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                mj9 mj9Var2 = wgbVar.b.u1;
                if (mj9Var2 != null) {
                    mj9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
