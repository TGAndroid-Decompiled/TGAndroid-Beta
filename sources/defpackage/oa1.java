package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
public final class oa1 extends AnimatorListenerAdapter {
    public final AtomicBoolean a;
    public final dd6 b;
    public final String c;

    public oa1(AtomicBoolean atomicBoolean, dd6 dd6Var, String str) {
        this.a = atomicBoolean;
        this.b = dd6Var;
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
