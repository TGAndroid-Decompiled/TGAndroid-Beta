package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class dbd {
    public cbd a;

    public dbd(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new bbd(ef3.b(i, interpolator, j));
        } else {
            this.a = new cbd(i, interpolator, j);
        }
    }
}
