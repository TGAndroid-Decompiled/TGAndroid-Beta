package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class m7d {
    public l7d a;

    public m7d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new k7d(ae3.b(i, interpolator, j));
        } else {
            this.a = new l7d(i, interpolator, j);
        }
    }
}
