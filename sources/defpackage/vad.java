package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
public final class vad {
    public uad a;

    public vad(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new tad(cf3.b(i, interpolator, j));
        } else {
            this.a = new uad(i, interpolator, j);
        }
    }
}
