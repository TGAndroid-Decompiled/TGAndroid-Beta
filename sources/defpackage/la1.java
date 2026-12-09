package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
public final class la1 extends AnimatorListenerAdapter {
    public final AtomicBoolean a;
    public final ic6 b;
    public final String c;

    public la1(AtomicBoolean atomicBoolean, ic6 ic6Var, String str) {
        this.a = atomicBoolean;
        this.b = ic6Var;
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
