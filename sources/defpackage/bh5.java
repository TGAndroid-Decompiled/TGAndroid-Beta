package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class bh5 extends AnimatorListenerAdapter {
    public final ah5 a;
    public final kd b;
    public final WindowManager c;
    public final FrameLayout d;
    public final m91 e;
    public final ch5 f;

    public bh5(ch5 ch5Var, ah5 ah5Var, kd kdVar, WindowManager windowManager, FrameLayout frameLayout, m91 m91Var) {
        this.f = ch5Var;
        this.a = ah5Var;
        this.b = kdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = m91Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        rv7.f(this.f.h).d(new l25(this.a, this.b, this.c, this.d, this.e, (byte) 7));
    }
}
