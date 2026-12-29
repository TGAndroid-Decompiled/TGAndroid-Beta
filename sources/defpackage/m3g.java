package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class m3g {
    public l3g a;

    public m3g(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new k3g(pf3.b(i, interpolator, j));
        } else {
            this.a = new l3g(i, interpolator, j);
        }
    }
}
