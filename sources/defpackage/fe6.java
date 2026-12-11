package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class fe6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final ge6 c;

    public fe6(ge6 ge6Var, float f, byte b) {
        this.a = b;
        this.c = ge6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        ge6 ge6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = ge6Var.f;
                int x0 = jwb.x0(null, jwb.y6, false);
                int x02 = jwb.x0(null, jwb.n6, false);
                ge6Var.s = f;
                textView.setTextColor(vo2.f(f, x0, x02));
                return;
            default:
                TextView textView2 = ge6Var.d;
                int x03 = jwb.x0(null, jwb.y6, false);
                int x04 = jwb.x0(null, jwb.n6, false);
                ge6Var.x = f;
                textView2.setTextColor(vo2.f(f, x03, x04));
                return;
        }
    }
}
