package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class lc5 extends AnimatorListenerAdapter {
    public final kc5 a;
    public final zd b;
    public final WindowManager c;
    public final FrameLayout d;
    public final a91 e;
    public final mc5 f;

    public lc5(mc5 mc5Var, kc5 kc5Var, zd zdVar, WindowManager windowManager, FrameLayout frameLayout, a91 a91Var) {
        this.f = mc5Var;
        this.a = kc5Var;
        this.b = zdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = a91Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        op7.f(this.f.h).d(new my4(this.a, this.b, this.c, this.d, this.e, (byte) 7));
    }
}
