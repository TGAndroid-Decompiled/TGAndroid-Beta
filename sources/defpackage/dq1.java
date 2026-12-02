package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
import org.telegram.ui.Components.RadialProgressView;
public final class dq1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final bw1 d;

    public dq1(bw1 bw1Var, boolean z, boolean z2, boolean z3) {
        this.d = bw1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        bw1 bw1Var = this.d;
        bw1Var.b3 = null;
        ImageView imageView = bw1Var.Y2;
        int i3 = 4;
        if (this.a) {
            i = 0;
        } else {
            i = 4;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = bw1Var.a3;
        if (this.b) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        imageView2.setVisibility(i2);
        RadialProgressView radialProgressView = bw1Var.Z2;
        if (this.c) {
            i3 = 0;
        }
        radialProgressView.setVisibility(i3);
    }
}
