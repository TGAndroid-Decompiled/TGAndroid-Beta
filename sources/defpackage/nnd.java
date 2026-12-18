package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class nnd {
    public mnd a;

    public nnd(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new lnd(nh3.b(i, interpolator, j));
        } else {
            this.a = new mnd(i, interpolator, j);
        }
    }
}
