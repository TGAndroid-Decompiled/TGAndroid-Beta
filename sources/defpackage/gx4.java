package defpackage;

import java.lang.ref.WeakReference;
public final class gx4 implements ix4 {
    public final WeakReference a;
    public final hx4 b;

    public gx4(WeakReference weakReference, hx4 hx4Var) {
        this.a = weakReference;
        this.b = hx4Var;
    }

    @Override
    public final void a(fx4 fx4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            jx4.a().c(this);
        } else {
            this.b.b(obj, fx4Var, iArr);
        }
    }
}
