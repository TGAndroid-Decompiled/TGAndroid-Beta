package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class hf6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final if6 c;

    public hf6(if6 if6Var, float f, byte b) {
        this.a = b;
        this.c = if6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        if6 if6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = if6Var.f;
                int v0 = aje.v0(null, aje.s6, false);
                int v02 = aje.v0(null, aje.h6, false);
                if6Var.s = f;
                textView.setTextColor(ro2.f(f, v0, v02));
                return;
            default:
                TextView textView2 = if6Var.d;
                int v03 = aje.v0(null, aje.s6, false);
                int v04 = aje.v0(null, aje.h6, false);
                if6Var.x = f;
                textView2.setTextColor(ro2.f(f, v03, v04));
                return;
        }
    }
}
