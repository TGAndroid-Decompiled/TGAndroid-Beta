package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class os9 implements Iterable {
    public final hk6 a;

    public os9(ns9 ns9Var, Interpolator interpolator, long j) {
        this.a = new hk6(new ct4(this, ns9Var, false, (byte) 25), interpolator, j);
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
