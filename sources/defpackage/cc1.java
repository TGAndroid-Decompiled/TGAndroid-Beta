package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
public final class cc1 extends AnimatorListenerAdapter {
    public final AtomicBoolean a;
    public final tj6 b;
    public final String c;

    public cc1(AtomicBoolean atomicBoolean, tj6 tj6Var, String str) {
        this.a = atomicBoolean;
        this.b = tj6Var;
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
