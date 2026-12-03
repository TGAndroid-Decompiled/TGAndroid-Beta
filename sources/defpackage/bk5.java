package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final fk5 b;

    public bk5(fk5 fk5Var, byte b) {
        this.a = b;
        this.b = fk5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fk5 fk5Var = this.b;
        switch (b) {
            case 0:
                fk5Var.d = null;
                qc5 qc5Var = new qc5(this, (byte) 10);
                fk5Var.e = qc5Var;
                ol.e3(qc5Var, fk5Var.w);
                return;
            default:
                fk5Var.setVisibility(4);
                fk5Var.c = null;
                fk5Var.d = null;
                return;
        }
    }
}
