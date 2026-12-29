package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vk4 extends AnimatorListenerAdapter {
    public final byte a;
    public final cl4 b;

    public vk4(cl4 cl4Var, byte b) {
        this.a = b;
        this.b = cl4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cl4 cl4Var = this.b;
        switch (b) {
            case 0:
                if (cl4Var.G0 == animator) {
                    cl4Var.G0 = null;
                    return;
                }
                return;
            default:
                cl4Var.c0 = cl4Var.h0;
                cl4Var.g0 = cl4Var.k0;
                cl4Var.d0 = cl4Var.i0;
                cl4Var.e0 = cl4Var.j0;
                cl4Var.h0 = -1;
                cl4Var.i0 = -1;
                cl4Var.j0 = -1;
                cl4Var.k0 = -1;
                return;
        }
    }
}
