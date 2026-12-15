package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rm5 extends AnimatorListenerAdapter {
    public final byte a;
    public final vm5 b;

    public rm5(vm5 vm5Var, byte b) {
        this.a = b;
        this.b = vm5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vm5 vm5Var = this.b;
        switch (b) {
            case 0:
                vm5Var.d = null;
                wb5 wb5Var = new wb5(this, (byte) 13);
                vm5Var.e = wb5Var;
                bm.g3(wb5Var, vm5Var.w);
                return;
            default:
                vm5Var.setVisibility(4);
                vm5Var.c = null;
                vm5Var.d = null;
                return;
        }
    }
}
