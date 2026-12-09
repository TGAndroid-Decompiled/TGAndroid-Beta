package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class skb extends AnimatorListenerAdapter {
    public final byte a;
    public final ikb b;

    public skb(ikb ikbVar, byte b) {
        this.a = b;
        this.b = ikbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ikb ikbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                zkb zkbVar = ikbVar.b;
                nm9 nm9Var = zkbVar.u1;
                if (nm9Var != null) {
                    nm9Var.b();
                    zkbVar.w.removeView(zkbVar.u1);
                }
                zkbVar.u1 = null;
                zkbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                nm9 nm9Var2 = ikbVar.b.u1;
                if (nm9Var2 != null) {
                    nm9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
