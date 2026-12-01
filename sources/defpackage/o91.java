package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
public final class o91 extends AnimatorListenerAdapter {
    public final AtomicBoolean a;
    public final t96 b;
    public final String c;

    public o91(AtomicBoolean atomicBoolean, t96 t96Var, String str) {
        this.a = atomicBoolean;
        this.b = t96Var;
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
