package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
public final class la1 extends AnimatorListenerAdapter {
    public final AtomicBoolean a;
    public final ud6 b;
    public final String c;

    public la1(AtomicBoolean atomicBoolean, ud6 ud6Var, String str) {
        this.a = atomicBoolean;
        this.b = ud6Var;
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
