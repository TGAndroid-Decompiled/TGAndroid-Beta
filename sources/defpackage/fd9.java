package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class fd9 implements Iterable {
    public final e86 a;

    public fd9(ed9 ed9Var, Interpolator interpolator, long j) {
        this.a = new e86(new rn4(this, ed9Var, false, (byte) 24), interpolator, j);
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
