package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
import org.telegram.ui.Components.RadialProgressView;
public final class kq1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final gw1 d;

    public kq1(gw1 gw1Var, boolean z, boolean z2, boolean z3) {
        this.d = gw1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        gw1 gw1Var = this.d;
        gw1Var.b3 = null;
        ImageView imageView = gw1Var.Y2;
        int i3 = 4;
        if (this.a) {
            i = 0;
        } else {
            i = 4;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = gw1Var.a3;
        if (this.b) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        imageView2.setVisibility(i2);
        RadialProgressView radialProgressView = gw1Var.Z2;
        if (this.c) {
            i3 = 0;
        }
        radialProgressView.setVisibility(i3);
    }
}
