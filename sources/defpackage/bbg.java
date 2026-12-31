package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class bbg {
    public abg a;

    public bbg(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new zag(yd3.b(i, interpolator, j));
        } else {
            this.a = new abg(i, interpolator, j);
        }
    }
}
