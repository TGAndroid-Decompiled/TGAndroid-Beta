package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class ej9 implements Iterable {
    public final wd6 a;

    public ej9(dj9 dj9Var, Interpolator interpolator, long j) {
        this.a = new wd6(new cj9(this, dj9Var, (byte) 0), interpolator, j);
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
