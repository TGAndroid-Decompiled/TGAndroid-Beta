package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class cdd {
    public bdd a;

    public cdd(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new add(pf3.b(i, interpolator, j));
        } else {
            this.a = new bdd(i, interpolator, j);
        }
    }
}
