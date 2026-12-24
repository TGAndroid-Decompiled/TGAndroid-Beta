package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ec1 extends AnimatorListenerAdapter {
    public final AtomicBoolean a;
    public final vj6 b;
    public final String c;

    public ec1(AtomicBoolean atomicBoolean, vj6 vj6Var, String str) {
        this.a = atomicBoolean;
        this.b = vj6Var;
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
