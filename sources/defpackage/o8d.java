package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class o8d {
    public n8d a;

    public o8d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new m8d(ue3.b(i, interpolator, j));
        } else {
            this.a = new n8d(i, interpolator, j);
        }
    }
}
