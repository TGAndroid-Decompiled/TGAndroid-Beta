package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class an5 extends AnimatorListenerAdapter {
    public final zm5 a;
    public final me b;
    public final WindowManager c;
    public final FrameLayout d;
    public final bb1 e;
    public final bn5 f;

    public an5(bn5 bn5Var, zm5 zm5Var, me meVar, WindowManager windowManager, FrameLayout frameLayout, bb1 bb1Var) {
        this.f = bn5Var;
        this.a = zm5Var;
        this.b = meVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = bb1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        v28.f(this.f.h).d(new m75(this.a, this.b, this.c, this.d, this.e, (byte) 8));
    }
}
