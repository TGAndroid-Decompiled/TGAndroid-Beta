package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
import org.telegram.ui.Components.RadialProgressView;
public final class hr1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final zw1 d;

    public hr1(zw1 zw1Var, boolean z, boolean z2, boolean z3) {
        this.d = zw1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        zw1 zw1Var = this.d;
        zw1Var.e3 = null;
        ImageView imageView = zw1Var.b3;
        int i3 = 4;
        if (this.a) {
            i = 0;
        } else {
            i = 4;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = zw1Var.d3;
        if (this.b) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        imageView2.setVisibility(i2);
        RadialProgressView radialProgressView = zw1Var.c3;
        if (this.c) {
            i3 = 0;
        }
        radialProgressView.setVisibility(i3);
    }
}
