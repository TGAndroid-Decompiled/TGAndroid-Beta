package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
public final class c91 extends AnimatorListenerAdapter {
    public final AtomicBoolean a;
    public final s76 b;
    public final String c;

    public c91(AtomicBoolean atomicBoolean, s76 s76Var, String str) {
        this.a = atomicBoolean;
        this.b = s76Var;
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
