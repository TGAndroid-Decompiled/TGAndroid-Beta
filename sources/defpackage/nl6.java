package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class nl6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final ol6 c;

    public nl6(ol6 ol6Var, float f, byte b) {
        this.a = b;
        this.c = ol6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        ol6 ol6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = ol6Var.f;
                int v0 = ord.v0(null, ord.s6, false);
                int v02 = ord.v0(null, ord.h6, false);
                ol6Var.s = f;
                textView.setTextColor(gr2.f(f, v0, v02));
                return;
            default:
                TextView textView2 = ol6Var.d;
                int v03 = ord.v0(null, ord.s6, false);
                int v04 = ord.v0(null, ord.h6, false);
                ol6Var.x = f;
                textView2.setTextColor(gr2.f(f, v03, v04));
                return;
        }
    }
}
