package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class tl6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final ul6 c;

    public tl6(ul6 ul6Var, float f, byte b) {
        this.a = b;
        this.c = ul6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        ul6 ul6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = ul6Var.f;
                int v0 = l8c.v0(null, l8c.s6, false);
                int v02 = l8c.v0(null, l8c.h6, false);
                ul6Var.s = f;
                textView.setTextColor(or2.f(f, v0, v02));
                return;
            default:
                TextView textView2 = ul6Var.d;
                int v03 = l8c.v0(null, l8c.s6, false);
                int v04 = l8c.v0(null, l8c.h6, false);
                ul6Var.x = f;
                textView2.setTextColor(or2.f(f, v03, v04));
                return;
        }
    }
}
