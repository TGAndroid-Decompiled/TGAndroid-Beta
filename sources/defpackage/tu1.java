package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tu1 extends AnimatorListenerAdapter {
    public final byte a;
    public final vk7 b;

    public tu1(vk7 vk7Var, byte b) {
        this.a = b;
        this.b = vk7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vk7 vk7Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                vk7Var.u(1.0f);
                return;
            default:
                super.onAnimationEnd(animator);
                vk7Var.u(1.0f);
                return;
        }
    }
}
