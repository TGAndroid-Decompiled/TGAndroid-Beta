package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ba1 extends AnimatorListenerAdapter {
    public final AtomicBoolean a;
    public final oa6 b;
    public final String c;

    public ba1(AtomicBoolean atomicBoolean, oa6 oa6Var, String str) {
        this.a = atomicBoolean;
        this.b = oa6Var;
        this.c = str;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        AtomicBoolean atomicBoolean = this.a;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            this.b.setText(this.c);
        }
    }
}
