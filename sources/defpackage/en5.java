package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class en5 extends AnimatorListenerAdapter {
    public final dn5 a;
    public final me b;
    public final WindowManager c;
    public final FrameLayout d;
    public final db1 e;
    public final fn5 f;

    public en5(fn5 fn5Var, dn5 dn5Var, me meVar, WindowManager windowManager, FrameLayout frameLayout, db1 db1Var) {
        this.f = fn5Var;
        this.a = dn5Var;
        this.b = meVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = db1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        j38.f(this.f.h).d(new p75(this.a, this.b, this.c, this.d, this.e, (byte) 8));
    }
}
