package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class or9 implements Iterable {
    public final fk6 a;

    public or9(nr9 nr9Var, Interpolator interpolator, long j) {
        this.a = new fk6(new at4(this, nr9Var, false, (byte) 25), interpolator, j);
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
