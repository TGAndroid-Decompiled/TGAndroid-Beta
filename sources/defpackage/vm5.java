package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class vm5 extends AnimatorListenerAdapter {
    public final um5 a;
    public final me b;
    public final WindowManager c;
    public final FrameLayout d;
    public final xa1 e;
    public final wm5 f;

    public vm5(wm5 wm5Var, um5 um5Var, me meVar, WindowManager windowManager, FrameLayout frameLayout, xa1 xa1Var) {
        this.f = wm5Var;
        this.a = um5Var;
        this.b = meVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = xa1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        e38.f(this.f.h).d(new j75(this.a, this.b, this.c, this.d, this.e, (byte) 8));
    }
}
