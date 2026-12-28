package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class rzf {
    public qzf a;

    public rzf(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new pzf(of3.b(i, interpolator, j));
        } else {
            this.a = new qzf(i, interpolator, j);
        }
    }
}
