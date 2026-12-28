package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class qh5 extends AnimatorListenerAdapter {
    public final ph5 a;
    public final ie b;
    public final WindowManager c;
    public final FrameLayout d;
    public final s91 e;
    public final rh5 f;

    public qh5(rh5 rh5Var, ph5 ph5Var, ie ieVar, WindowManager windowManager, FrameLayout frameLayout, s91 s91Var) {
        this.f = rh5Var;
        this.a = ph5Var;
        this.b = ieVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = s91Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        yv7.f(this.f.h).d(new i35(this.a, this.b, this.c, this.d, this.e, (byte) 8));
    }
}
