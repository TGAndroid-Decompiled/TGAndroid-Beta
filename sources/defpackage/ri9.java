package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class ri9 implements Iterable {
    public final tc6 a;

    public ri9(qi9 qi9Var, Interpolator interpolator, long j) {
        this.a = new tc6(new bq4(this, qi9Var, false, (byte) 21), interpolator, j);
    }

    public final void h(Object obj, boolean z) {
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
