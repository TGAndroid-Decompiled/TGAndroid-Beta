package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class tod {
    public sod a;

    public tod(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new rod(qi3.b(i, interpolator, j));
        } else {
            this.a = new sod(i, interpolator, j);
        }
    }
}
