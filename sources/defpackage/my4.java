package defpackage;

import java.lang.ref.WeakReference;
public final class my4 implements oy4 {
    public final WeakReference a;
    public final ny4 b;

    public my4(WeakReference weakReference, ny4 ny4Var) {
        this.a = weakReference;
        this.b = ny4Var;
    }

    @Override
    public final void a(ly4 ly4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            py4.a().c(this);
        } else {
            this.b.c(obj, ly4Var, iArr);
        }
    }
}
