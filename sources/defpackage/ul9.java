package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class ul9 implements Iterable {
    public final ge6 a;

    public ul9(tl9 tl9Var, Interpolator interpolator, long j) {
        this.a = new ge6(new xq4(this, tl9Var, false, (byte) 23), interpolator, j);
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
