package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class kk6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final lk6 c;

    public kk6(lk6 lk6Var, float f, byte b) {
        this.a = b;
        this.c = lk6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        lk6 lk6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = lk6Var.f;
                int v0 = j6c.v0(null, j6c.s6, false);
                int v02 = j6c.v0(null, j6c.h6, false);
                lk6Var.s = f;
                textView.setTextColor(lq2.f(f, v0, v02));
                return;
            default:
                TextView textView2 = lk6Var.d;
                int v03 = j6c.v0(null, j6c.s6, false);
                int v04 = j6c.v0(null, j6c.h6, false);
                lk6Var.x = f;
                textView2.setTextColor(lq2.f(f, v03, v04));
                return;
        }
    }
}
