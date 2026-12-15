package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class ch5 extends AnimatorListenerAdapter {
    public final bh5 a;
    public final kd b;
    public final WindowManager c;
    public final FrameLayout d;
    public final m91 e;
    public final dh5 f;

    public ch5(dh5 dh5Var, bh5 bh5Var, kd kdVar, WindowManager windowManager, FrameLayout frameLayout, m91 m91Var) {
        this.f = dh5Var;
        this.a = bh5Var;
        this.b = kdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = m91Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        sv7.f(this.f.h).d(new m25(this.a, this.b, this.c, this.d, this.e, (byte) 7));
    }
}
