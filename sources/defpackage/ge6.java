package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class ge6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final he6 c;

    public ge6(he6 he6Var, float f, byte b) {
        this.a = b;
        this.c = he6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        he6 he6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = he6Var.f;
                int x0 = nwb.x0(null, nwb.y6, false);
                int x02 = nwb.x0(null, nwb.n6, false);
                he6Var.s = f;
                textView.setTextColor(vo2.f(f, x0, x02));
                return;
            default:
                TextView textView2 = he6Var.d;
                int x03 = nwb.x0(null, nwb.y6, false);
                int x04 = nwb.x0(null, nwb.n6, false);
                he6Var.x = f;
                textView2.setTextColor(vo2.f(f, x03, x04));
                return;
        }
    }
}
