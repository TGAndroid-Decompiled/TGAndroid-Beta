package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ca1 extends AnimatorListenerAdapter {
    public final AtomicBoolean a;
    public final n86 b;
    public final String c;

    public ca1(AtomicBoolean atomicBoolean, n86 n86Var, String str) {
        this.a = atomicBoolean;
        this.b = n86Var;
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
