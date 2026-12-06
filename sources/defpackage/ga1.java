package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ga1 extends AnimatorListenerAdapter {
    public final AtomicBoolean a;
    public final db6 b;
    public final String c;

    public ga1(AtomicBoolean atomicBoolean, db6 db6Var, String str) {
        this.a = atomicBoolean;
        this.b = db6Var;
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
