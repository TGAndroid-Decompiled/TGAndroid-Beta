package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class ob5 extends AnimatorListenerAdapter {
    public final nb5 a;
    public final yc b;
    public final WindowManager c;
    public final FrameLayout d;
    public final a81 e;
    public final pb5 f;

    public ob5(pb5 pb5Var, nb5 nb5Var, yc ycVar, WindowManager windowManager, FrameLayout frameLayout, a81 a81Var) {
        this.f = pb5Var;
        this.a = nb5Var;
        this.b = ycVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = a81Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ep7.f(this.f.h).d(new qx4(this.a, this.b, this.c, this.d, this.e, (byte) 7));
    }
}
