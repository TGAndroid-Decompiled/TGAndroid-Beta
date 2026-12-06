package defpackage;

import java.lang.ref.WeakReference;
public final class ux4 implements wx4 {
    public final WeakReference a;
    public final vx4 b;

    public ux4(WeakReference weakReference, vx4 vx4Var) {
        this.a = weakReference;
        this.b = vx4Var;
    }

    @Override
    public final void a(tx4 tx4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            xx4.a().c(this);
        } else {
            this.b.b(obj, tx4Var, iArr);
        }
    }
}
