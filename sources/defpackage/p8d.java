package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class p8d {
    public o8d a;

    public p8d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new n8d(te3.b(i, interpolator, j));
        } else {
            this.a = new o8d(i, interpolator, j);
        }
    }
}
