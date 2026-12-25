package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class rl6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final sl6 c;

    public rl6(sl6 sl6Var, float f, byte b) {
        this.a = b;
        this.c = sl6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        sl6 sl6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = sl6Var.f;
                int v0 = d7c.v0(null, d7c.s6, false);
                int v02 = d7c.v0(null, d7c.h6, false);
                sl6Var.s = f;
                textView.setTextColor(mr2.f(f, v0, v02));
                return;
            default:
                TextView textView2 = sl6Var.d;
                int v03 = d7c.v0(null, d7c.s6, false);
                int v04 = d7c.v0(null, d7c.h6, false);
                sl6Var.x = f;
                textView2.setTextColor(mr2.f(f, v03, v04));
                return;
        }
    }
}
