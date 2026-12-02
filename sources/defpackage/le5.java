package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class le5 extends AnimatorListenerAdapter {
    public final ke5 a;
    public final gd b;
    public final WindowManager c;
    public final FrameLayout d;
    public final x81 e;
    public final me5 f;

    public le5(me5 me5Var, ke5 ke5Var, gd gdVar, WindowManager windowManager, FrameLayout frameLayout, x81 x81Var) {
        this.f = me5Var;
        this.a = ke5Var;
        this.b = gdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = x81Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        es7.f(this.f.h).d(new c05(this.a, this.b, this.c, this.d, this.e, (byte) 7));
    }
}
