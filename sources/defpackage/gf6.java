package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class gf6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final hf6 c;

    public gf6(hf6 hf6Var, float f, byte b) {
        this.a = b;
        this.c = hf6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        hf6 hf6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = hf6Var.f;
                int v0 = gyb.v0(null, gyb.s6, false);
                int v02 = gyb.v0(null, gyb.h6, false);
                hf6Var.s = f;
                textView.setTextColor(hp2.f(f, v0, v02));
                return;
            default:
                TextView textView2 = hf6Var.d;
                int v03 = gyb.v0(null, gyb.s6, false);
                int v04 = gyb.v0(null, gyb.h6, false);
                hf6Var.x = f;
                textView2.setTextColor(hp2.f(f, v03, v04));
                return;
        }
    }
}
