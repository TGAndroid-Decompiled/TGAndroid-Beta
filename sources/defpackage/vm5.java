package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vm5 extends AnimatorListenerAdapter {
    public final byte a;
    public final zm5 b;

    public vm5(zm5 zm5Var, byte b) {
        this.a = b;
        this.b = zm5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zm5 zm5Var = this.b;
        switch (b) {
            case 0:
                zm5Var.d = null;
                r45 r45Var = new r45(this, (byte) 22);
                zm5Var.e = r45Var;
                nm.i3(r45Var, zm5Var.w);
                return;
            default:
                zm5Var.setVisibility(4);
                zm5Var.c = null;
                zm5Var.d = null;
                return;
        }
    }
}
