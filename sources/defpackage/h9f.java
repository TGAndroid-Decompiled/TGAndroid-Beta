package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class h9f {
    public g9f a;

    public h9f(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new f9f(ji3.b(i, interpolator, j));
        } else {
            this.a = new g9f(i, interpolator, j);
        }
    }
}
