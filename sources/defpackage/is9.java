package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class is9 implements Iterable {
    public final bk6 a;

    public is9(hs9 hs9Var, Interpolator interpolator, long j) {
        this.a = new bk6(new us4(this, hs9Var, false, (byte) 25), interpolator, j);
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
