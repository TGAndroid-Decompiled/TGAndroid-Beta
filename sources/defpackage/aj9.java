package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class aj9 implements Iterable {
    public final uc6 a;

    public aj9(zi9 zi9Var, Interpolator interpolator, long j) {
        this.a = new uc6(new dq4(this, zi9Var, false, (byte) 21), interpolator, j);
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
