package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class p7d {
    public o7d a;

    public p7d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new n7d(ae3.b(i, interpolator, j));
        } else {
            this.a = new o7d(i, interpolator, j);
        }
    }
}
