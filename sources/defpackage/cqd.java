package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class cqd {
    public bqd a;

    public cqd(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new aqd(si3.b(i, interpolator, j));
        } else {
            this.a = new bqd(i, interpolator, j);
        }
    }
}
