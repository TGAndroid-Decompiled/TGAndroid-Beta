package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class ke5 extends AnimatorListenerAdapter {
    public final je5 a;
    public final gd b;
    public final WindowManager c;
    public final FrameLayout d;
    public final x81 e;
    public final le5 f;

    public ke5(le5 le5Var, je5 je5Var, gd gdVar, WindowManager windowManager, FrameLayout frameLayout, x81 x81Var) {
        this.f = le5Var;
        this.a = je5Var;
        this.b = gdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = x81Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ds7.f(this.f.h).d(new b05(this.a, this.b, this.c, this.d, this.e, (byte) 7));
    }
}
