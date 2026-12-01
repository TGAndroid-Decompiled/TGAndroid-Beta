package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class q7d {
    public p7d a;

    public q7d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new o7d(ae3.b(i, interpolator, j));
        } else {
            this.a = new p7d(i, interpolator, j);
        }
    }
}
