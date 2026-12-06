package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class bd6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final cd6 c;

    public bd6(cd6 cd6Var, float f, byte b) {
        this.a = b;
        this.c = cd6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        cd6 cd6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = cd6Var.f;
                int x0 = svb.x0(null, svb.y6, false);
                int x02 = svb.x0(null, svb.n6, false);
                cd6Var.s = f;
                textView.setTextColor(qo2.f(f, x0, x02));
                return;
            default:
                TextView textView2 = cd6Var.d;
                int x03 = svb.x0(null, svb.y6, false);
                int x04 = svb.x0(null, svb.n6, false);
                cd6Var.x = f;
                textView2.setTextColor(qo2.f(f, x03, x04));
                return;
        }
    }
}
