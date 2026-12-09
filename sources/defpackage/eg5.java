package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class eg5 extends AnimatorListenerAdapter {
    public final dg5 a;
    public final kd b;
    public final WindowManager c;
    public final FrameLayout d;
    public final j91 e;
    public final fg5 f;

    public eg5(fg5 fg5Var, dg5 dg5Var, kd kdVar, WindowManager windowManager, FrameLayout frameLayout, j91 j91Var) {
        this.f = fg5Var;
        this.a = dg5Var;
        this.b = kdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = j91Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        dv7.f(this.f.h).d(new v15(this.a, this.b, this.c, this.d, this.e, (byte) 7));
    }
}
