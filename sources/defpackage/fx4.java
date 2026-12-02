package defpackage;

import java.lang.ref.WeakReference;
public final class fx4 implements hx4 {
    public final WeakReference a;
    public final gx4 b;

    public fx4(WeakReference weakReference, gx4 gx4Var) {
        this.a = weakReference;
        this.b = gx4Var;
    }

    @Override
    public final void a(ex4 ex4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            ix4.a().c(this);
        } else {
            this.b.b(obj, ex4Var, iArr);
        }
    }
}
