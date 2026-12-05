package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class ead {
    public dad a;

    public ead(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new cad(te3.b(i, interpolator, j));
        } else {
            this.a = new dad(i, interpolator, j);
        }
    }
}
