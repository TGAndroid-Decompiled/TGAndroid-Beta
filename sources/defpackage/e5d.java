package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class e5d {
    public d5d a;

    public e5d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new c5d(ce3.b(i, interpolator, j));
        } else {
            this.a = new d5d(i, interpolator, j);
        }
    }
}
