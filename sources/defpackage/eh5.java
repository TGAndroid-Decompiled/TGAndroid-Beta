package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class eh5 extends AnimatorListenerAdapter {
    public final dh5 a;
    public final kd b;
    public final WindowManager c;
    public final FrameLayout d;
    public final m91 e;
    public final fh5 f;

    public eh5(fh5 fh5Var, dh5 dh5Var, kd kdVar, WindowManager windowManager, FrameLayout frameLayout, m91 m91Var) {
        this.f = fh5Var;
        this.a = dh5Var;
        this.b = kdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = m91Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        uv7.f(this.f.h).d(new o25(this.a, this.b, this.c, this.d, this.e, (byte) 7));
    }
}
