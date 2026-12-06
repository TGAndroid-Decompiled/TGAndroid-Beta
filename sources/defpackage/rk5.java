package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final vk5 b;

    public rk5(vk5 vk5Var, byte b) {
        this.a = b;
        this.b = vk5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vk5 vk5Var = this.b;
        switch (b) {
            case 0:
                vk5Var.d = null;
                dd5 dd5Var = new dd5(this, (byte) 11);
                vk5Var.e = dd5Var;
                ul.f3(dd5Var, vk5Var.w);
                return;
            default:
                vk5Var.setVisibility(4);
                vk5Var.c = null;
                vk5Var.d = null;
                return;
        }
    }
}
