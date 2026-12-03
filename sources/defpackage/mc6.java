package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class mc6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final nc6 c;

    public mc6(nc6 nc6Var, float f, byte b) {
        this.a = b;
        this.c = nc6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        nc6 nc6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = nc6Var.f;
                int w0 = wtb.w0(null, wtb.y6, false);
                int w02 = wtb.w0(null, wtb.n6, false);
                nc6Var.s = f;
                textView.setTextColor(mo2.f(f, w0, w02));
                return;
            default:
                TextView textView2 = nc6Var.d;
                int w03 = wtb.w0(null, wtb.y6, false);
                int w04 = wtb.w0(null, wtb.n6, false);
                nc6Var.x = f;
                textView2.setTextColor(mo2.f(f, w03, w04));
                return;
        }
    }
}
