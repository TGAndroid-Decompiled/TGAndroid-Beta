package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class pcd {
    public ocd a;

    public pcd(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new ncd(pf3.b(i, interpolator, j));
        } else {
            this.a = new ocd(i, interpolator, j);
        }
    }
}
