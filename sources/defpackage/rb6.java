package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class rb6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final sb6 c;

    public rb6(sb6 sb6Var, float f, byte b) {
        this.a = b;
        this.c = sb6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        sb6 sb6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = sb6Var.f;
                int w0 = zsb.w0(null, zsb.y6, false);
                int w02 = zsb.w0(null, zsb.n6, false);
                sb6Var.s = f;
                textView.setTextColor(yn2.f(f, w0, w02));
                return;
            default:
                TextView textView2 = sb6Var.d;
                int w03 = zsb.w0(null, zsb.y6, false);
                int w04 = zsb.w0(null, zsb.n6, false);
                sb6Var.x = f;
                textView2.setTextColor(yn2.f(f, w03, w04));
                return;
        }
    }
}
