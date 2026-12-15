package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d68 extends AnimatorListenerAdapter {
    public final byte a;
    public final e68 b;

    public d68(e68 e68Var, byte b) {
        this.a = b;
        this.b = e68Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e68 e68Var = this.b;
        switch (b) {
            case 0:
                e68Var.K = null;
                e68Var.f.f(new j28(this, (byte) 2));
                return;
            default:
                e68Var.f.f(new j28(this, (byte) 3));
                return;
        }
    }
}
