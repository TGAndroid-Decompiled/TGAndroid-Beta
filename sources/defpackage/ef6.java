package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class ef6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final ff6 c;

    public ef6(ff6 ff6Var, float f, byte b) {
        this.a = b;
        this.c = ff6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        ff6 ff6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = ff6Var.f;
                int v0 = eyb.v0(null, eyb.s6, false);
                int v02 = eyb.v0(null, eyb.h6, false);
                ff6Var.s = f;
                textView.setTextColor(hp2.f(f, v0, v02));
                return;
            default:
                TextView textView2 = ff6Var.d;
                int v03 = eyb.v0(null, eyb.s6, false);
                int v04 = eyb.v0(null, eyb.h6, false);
                ff6Var.x = f;
                textView2.setTextColor(hp2.f(f, v03, v04));
                return;
        }
    }
}
