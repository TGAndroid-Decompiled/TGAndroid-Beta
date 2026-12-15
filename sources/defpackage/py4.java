package defpackage;

import java.lang.ref.WeakReference;
public final class py4 implements ry4 {
    public final WeakReference a;
    public final qy4 b;

    public py4(WeakReference weakReference, qy4 qy4Var) {
        this.a = weakReference;
        this.b = qy4Var;
    }

    @Override
    public final void a(oy4 oy4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            sy4.a().c(this);
        } else {
            this.b.c(obj, oy4Var, iArr);
        }
    }
}
