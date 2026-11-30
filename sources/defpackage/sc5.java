package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class sc5 extends AnimatorListenerAdapter {
    public final rc5 a;
    public final zc b;
    public final WindowManager c;
    public final FrameLayout d;
    public final a81 e;
    public final tc5 f;

    public sc5(tc5 tc5Var, rc5 rc5Var, zc zcVar, WindowManager windowManager, FrameLayout frameLayout, a81 a81Var) {
        this.f = tc5Var;
        this.a = rc5Var;
        this.b = zcVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = a81Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        lq7.f(this.f.h).d(new ly4(this.a, this.b, this.c, this.d, this.e, (byte) 7));
    }
}
