package defpackage;

import java.lang.ref.WeakReference;
public final class ny4 implements py4 {
    public final WeakReference a;
    public final oy4 b;

    public ny4(WeakReference weakReference, oy4 oy4Var) {
        this.a = weakReference;
        this.b = oy4Var;
    }

    @Override
    public final void a(my4 my4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            qy4.a().c(this);
        } else {
            this.b.c(obj, my4Var, iArr);
        }
    }
}
