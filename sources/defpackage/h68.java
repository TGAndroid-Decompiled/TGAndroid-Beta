package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h68 extends AnimatorListenerAdapter {
    public final byte a;
    public final i68 b;

    public h68(i68 i68Var, byte b) {
        this.a = b;
        this.b = i68Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i68 i68Var = this.b;
        switch (b) {
            case 0:
                i68Var.K = null;
                i68Var.f.f(new su7(this, (byte) 11));
                return;
            default:
                i68Var.f.f(new su7(this, (byte) 12));
                return;
        }
    }
}
