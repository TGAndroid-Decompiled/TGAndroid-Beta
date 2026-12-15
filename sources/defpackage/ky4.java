package defpackage;

import java.lang.ref.WeakReference;
public final class ky4 implements my4 {
    public final WeakReference a;
    public final ly4 b;

    public ky4(WeakReference weakReference, ly4 ly4Var) {
        this.a = weakReference;
        this.b = ly4Var;
    }

    @Override
    public final void a(jy4 jy4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            ny4.a().c(this);
        } else {
            this.b.c(obj, jy4Var, iArr);
        }
    }
}
