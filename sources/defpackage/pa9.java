package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pa9 extends AnimatorListenerAdapter {
    public final oa9 a;
    public final qa9 b;

    public pa9(qa9 qa9Var, oa9 oa9Var) {
        this.b = qa9Var;
        this.a = oa9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        oa9 oa9Var = this.a;
        oa9Var.setLayerType(0, null);
        this.b.d.removeView(oa9Var);
    }
}
