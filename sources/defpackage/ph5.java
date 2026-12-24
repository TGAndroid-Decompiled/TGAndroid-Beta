package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class ph5 extends AnimatorListenerAdapter {
    public final oh5 a;
    public final kd b;
    public final WindowManager c;
    public final FrameLayout d;
    public final j91 e;
    public final qh5 f;

    public ph5(qh5 qh5Var, oh5 oh5Var, kd kdVar, WindowManager windowManager, FrameLayout frameLayout, j91 j91Var) {
        this.f = qh5Var;
        this.a = oh5Var;
        this.b = kdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = j91Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        xw7.f(this.f.h).d(new n25(this.a, this.b, this.c, this.d, this.e, (byte) 8));
    }
}
