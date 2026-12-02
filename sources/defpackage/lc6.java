package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class lc6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final mc6 c;

    public lc6(mc6 mc6Var, float f, byte b) {
        this.a = b;
        this.c = mc6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        mc6 mc6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = mc6Var.f;
                int w0 = xtb.w0(null, xtb.y6, false);
                int w02 = xtb.w0(null, xtb.n6, false);
                mc6Var.s = f;
                textView.setTextColor(lo2.f(f, w0, w02));
                return;
            default:
                TextView textView2 = mc6Var.d;
                int w03 = xtb.w0(null, xtb.y6, false);
                int w04 = xtb.w0(null, xtb.n6, false);
                mc6Var.x = f;
                textView2.setTextColor(lo2.f(f, w03, w04));
                return;
        }
    }
}
