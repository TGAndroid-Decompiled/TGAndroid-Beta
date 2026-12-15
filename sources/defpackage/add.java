package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class add {
    public zcd a;

    public add(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new ycd(pf3.b(i, interpolator, j));
        } else {
            this.a = new zcd(i, interpolator, j);
        }
    }
}
