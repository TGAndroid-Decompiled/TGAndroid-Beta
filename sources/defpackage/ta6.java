package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class ta6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final ua6 c;

    public ta6(ua6 ua6Var, float f, byte b) {
        this.a = b;
        this.c = ua6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        ua6 ua6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = ua6Var.f;
                int w0 = xrb.w0(null, xrb.y6, false);
                int w02 = xrb.w0(null, xrb.n6, false);
                ua6Var.s = f;
                textView.setTextColor(fn2.f(f, w0, w02));
                return;
            default:
                TextView textView2 = ua6Var.d;
                int w03 = xrb.w0(null, xrb.y6, false);
                int w04 = xrb.w0(null, xrb.n6, false);
                ua6Var.x = f;
                textView2.setTextColor(fn2.f(f, w03, w04));
                return;
        }
    }
}
