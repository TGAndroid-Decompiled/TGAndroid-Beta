package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class lf9 implements Iterable {
    public final ma6 a;

    public lf9(kf9 kf9Var, Interpolator interpolator, long j) {
        this.a = new ma6(new xc9(this, kf9Var, false, (byte) 2), interpolator, j);
    }

    public final void c(Object obj, boolean z) {
        List list;
        if (obj != null) {
            list = Collections.singletonList(obj);
        } else {
            list = null;
        }
        this.a.m(list, z);
    }

    @Override
    public final Iterator iterator() {
        return this.a.b.iterator();
    }
}
