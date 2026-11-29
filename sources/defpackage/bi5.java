package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bi5 extends AnimatorListenerAdapter {
    public final byte a;
    public final fi5 b;

    public bi5(fi5 fi5Var, byte b) {
        this.a = b;
        this.b = fi5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fi5 fi5Var = this.b;
        switch (b) {
            case 0:
                fi5Var.d = null;
                na5 na5Var = new na5(this, (byte) 11);
                fi5Var.e = na5Var;
                hm.d3(na5Var, fi5Var.w);
                return;
            default:
                fi5Var.setVisibility(4);
                fi5Var.c = null;
                fi5Var.d = null;
                return;
        }
    }
}
