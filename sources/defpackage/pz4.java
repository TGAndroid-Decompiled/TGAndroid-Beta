package defpackage;

import java.lang.ref.WeakReference;
public final class pz4 implements rz4 {
    public final WeakReference a;
    public final qz4 b;

    public pz4(WeakReference weakReference, qz4 qz4Var) {
        this.a = weakReference;
        this.b = qz4Var;
    }

    @Override
    public final void a(oz4 oz4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            sz4.a().c(this);
        } else {
            this.b.b(obj, oz4Var, iArr);
        }
    }
}
