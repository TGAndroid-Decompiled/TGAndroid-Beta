package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class pd9 implements Iterable {
    public final z86 a;

    public pd9(od9 od9Var, Interpolator interpolator, long j) {
        this.a = new z86(new do4(this, od9Var, false, (byte) 23), interpolator, j);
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
