package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class mgd {
    public lgd a;

    public mgd(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new kgd(mf3.b(i, interpolator, j));
        } else {
            this.a = new lgd(i, interpolator, j);
        }
    }
}
