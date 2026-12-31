package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class ve5 extends AnimatorListenerAdapter {
    public final ue5 a;
    public final ke b;
    public final WindowManager c;
    public final FrameLayout d;
    public final h91 e;
    public final we5 f;

    public ve5(we5 we5Var, ue5 ue5Var, ke keVar, WindowManager windowManager, FrameLayout frameLayout, h91 h91Var) {
        this.f = we5Var;
        this.a = ue5Var;
        this.b = keVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = h91Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ws7.f(this.f.h).d(new t05(this.a, this.b, this.c, this.d, this.e, (byte) 8));
    }
}
