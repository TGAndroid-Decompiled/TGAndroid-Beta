package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vl5 extends AnimatorListenerAdapter {
    public final byte a;
    public final zl5 b;

    public vl5(zl5 zl5Var, byte b) {
        this.a = b;
        this.b = zl5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zl5 zl5Var = this.b;
        switch (b) {
            case 0:
                zl5Var.d = null;
                k75 k75Var = new k75(this, (byte) 15);
                zl5Var.e = k75Var;
                bm.g3(k75Var, zl5Var.w);
                return;
            default:
                zl5Var.setVisibility(4);
                zl5Var.c = null;
                zl5Var.d = null;
                return;
        }
    }
}
