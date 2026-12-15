package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fe9 extends AnimatorListenerAdapter {
    public final ee9 a;
    public final ge9 b;

    public fe9(ge9 ge9Var, ee9 ee9Var) {
        this.b = ge9Var;
        this.a = ee9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ee9 ee9Var = this.a;
        ee9Var.setLayerType(0, null);
        this.b.d.removeView(ee9Var);
    }
}
