package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class kad {
    public jad a;

    public kad(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new iad(ze3.b(i, interpolator, j));
        } else {
            this.a = new jad(i, interpolator, j);
        }
    }
}
