package defpackage;

import java.lang.ref.WeakReference;
public final class ov4 implements qv4 {
    public final WeakReference a;
    public final pv4 b;

    public ov4(WeakReference weakReference, pv4 pv4Var) {
        this.a = weakReference;
        this.b = pv4Var;
    }

    @Override
    public final void a(nv4 nv4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            rv4.a().c(this);
        } else {
            this.b.d(obj, nv4Var, iArr);
        }
    }
}
