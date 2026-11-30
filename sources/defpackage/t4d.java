package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class t4d {
    public s4d a;

    public t4d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new r4d(dd3.b(i, interpolator, j));
        } else {
            this.a = new s4d(i, interpolator, j);
        }
    }
}
