package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
public final class fb1 extends AnimatorListenerAdapter {
    public final AtomicBoolean a;
    public final mi6 b;
    public final String c;

    public fb1(AtomicBoolean atomicBoolean, mi6 mi6Var, String str) {
        this.a = atomicBoolean;
        this.b = mi6Var;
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
