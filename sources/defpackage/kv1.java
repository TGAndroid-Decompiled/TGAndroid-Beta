package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kv1 extends AnimatorListenerAdapter {
    public final tk7 a;

    public kv1(tk7 tk7Var) {
        this.a = tk7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.q(1.0f);
    }
}
