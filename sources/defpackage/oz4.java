package defpackage;

import java.lang.ref.WeakReference;
public final class oz4 implements qz4 {
    public final WeakReference a;
    public final pz4 b;

    public oz4(WeakReference weakReference, pz4 pz4Var) {
        this.a = weakReference;
        this.b = pz4Var;
    }

    @Override
    public final void a(nz4 nz4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            rz4.a().c(this);
        } else {
            this.b.a(obj, nz4Var, iArr);
        }
    }
}
