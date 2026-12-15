package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class tj9 implements Iterable {
    public final pd6 a;

    public tj9(sj9 sj9Var, Interpolator interpolator, long j) {
        this.a = new pd6(new oq4(this, sj9Var, false, (byte) 21), interpolator, j);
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
