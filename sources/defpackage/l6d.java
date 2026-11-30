package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class l6d {
    public k6d a;

    public l6d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new j6d(gd3.b(i, interpolator, j));
        } else {
            this.a = new k6d(i, interpolator, j);
        }
    }
}
