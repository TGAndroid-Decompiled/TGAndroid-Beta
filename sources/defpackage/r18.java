package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class r18 extends AnimatorListenerAdapter {
    public final byte a;
    public final s18 b;

    public r18(s18 s18Var, byte b) {
        this.a = b;
        this.b = s18Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s18 s18Var = this.b;
        switch (b) {
            case 0:
                s18Var.K = null;
                s18Var.f.f(new ja7(this, (byte) 22));
                return;
            default:
                s18Var.f.f(new ja7(this, (byte) 23));
                return;
        }
    }
}
