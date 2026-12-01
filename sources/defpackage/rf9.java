package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class rf9 implements Iterable {
    public final fa6 a;

    public rf9(qf9 qf9Var, Interpolator interpolator, long j) {
        this.a = new fa6(new zo4(this, qf9Var, false, (byte) 23), interpolator, j);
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
