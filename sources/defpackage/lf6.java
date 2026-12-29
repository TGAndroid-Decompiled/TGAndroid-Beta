package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class lf6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final mf6 c;

    public lf6(mf6 mf6Var, float f, byte b) {
        this.a = b;
        this.c = mf6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        mf6 mf6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = mf6Var.f;
                int v0 = yle.v0(null, yle.s6, false);
                int v02 = yle.v0(null, yle.h6, false);
                mf6Var.s = f;
                textView.setTextColor(so2.f(f, v0, v02));
                return;
            default:
                TextView textView2 = mf6Var.d;
                int v03 = yle.v0(null, yle.s6, false);
                int v04 = yle.v0(null, yle.h6, false);
                mf6Var.x = f;
                textView2.setTextColor(so2.f(f, v03, v04));
                return;
        }
    }
}
