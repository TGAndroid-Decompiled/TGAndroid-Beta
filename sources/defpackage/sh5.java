package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class sh5 extends AnimatorListenerAdapter {
    public final rh5 a;
    public final ie b;
    public final WindowManager c;
    public final FrameLayout d;
    public final t91 e;
    public final th5 f;

    public sh5(th5 th5Var, rh5 rh5Var, ie ieVar, WindowManager windowManager, FrameLayout frameLayout, t91 t91Var) {
        this.f = th5Var;
        this.a = rh5Var;
        this.b = ieVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = t91Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ex7.f(this.f.h).d(new j35(this.a, this.b, this.c, this.d, this.e, (byte) 8));
    }
}
