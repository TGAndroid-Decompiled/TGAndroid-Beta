package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class md5 extends AnimatorListenerAdapter {
    public final byte a;
    public final rd5 b;

    public md5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rd5 rd5Var = this.b;
        switch (b) {
            case 0:
                rd5Var.b.setVisibility(8);
                rd5Var.F = false;
                rd5Var.G = 0.0f;
                return;
            default:
                rd5Var.e.setVisibility(8);
                return;
        }
    }
}
