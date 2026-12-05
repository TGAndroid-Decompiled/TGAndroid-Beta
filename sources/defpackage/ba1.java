package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ba1 extends AnimatorListenerAdapter {
    public final AtomicBoolean a;
    public final ya6 b;
    public final String c;

    public ba1(AtomicBoolean atomicBoolean, ya6 ya6Var, String str) {
        this.a = atomicBoolean;
        this.b = ya6Var;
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
