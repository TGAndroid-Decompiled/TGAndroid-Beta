package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class me5 extends AnimatorListenerAdapter {
    public final le5 a;
    public final hd b;
    public final WindowManager c;
    public final FrameLayout d;
    public final y81 e;
    public final ne5 f;

    public me5(ne5 ne5Var, le5 le5Var, hd hdVar, WindowManager windowManager, FrameLayout frameLayout, y81 y81Var) {
        this.f = ne5Var;
        this.a = le5Var;
        this.b = hdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = y81Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        es7.f(this.f.h).d(new d05(this.a, this.b, this.c, this.d, this.e, (byte) 7));
    }
}
