package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class kc6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final lc6 c;

    public kc6(lc6 lc6Var, float f, byte b) {
        this.a = b;
        this.c = lc6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        lc6 lc6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = lc6Var.f;
                int w0 = wtb.w0(null, wtb.y6, false);
                int w02 = wtb.w0(null, wtb.n6, false);
                lc6Var.s = f;
                textView.setTextColor(lo2.f(f, w0, w02));
                return;
            default:
                TextView textView2 = lc6Var.d;
                int w03 = wtb.w0(null, wtb.y6, false);
                int w04 = wtb.w0(null, wtb.n6, false);
                lc6Var.x = f;
                textView2.setTextColor(lo2.f(f, w03, w04));
                return;
        }
    }
}
