package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mr5 extends AnimatorListenerAdapter {
    public final byte a;
    public final qr5 b;

    public mr5(qr5 qr5Var, byte b) {
        this.a = b;
        this.b = qr5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qr5 qr5Var = this.b;
        switch (b) {
            case 0:
                qr5Var.d = null;
                ff5 ff5Var = new ff5(this, (byte) 14);
                qr5Var.e = ff5Var;
                cm.g3(ff5Var, qr5Var.w);
                return;
            default:
                qr5Var.setVisibility(4);
                qr5Var.c = null;
                qr5Var.d = null;
                return;
        }
    }
}
