package defpackage;

import java.lang.ref.WeakReference;
public final class ex4 implements gx4 {
    public final WeakReference a;
    public final fx4 b;

    public ex4(WeakReference weakReference, fx4 fx4Var) {
        this.a = weakReference;
        this.b = fx4Var;
    }

    @Override
    public final void a(dx4 dx4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            hx4.a().c(this);
        } else {
            this.b.b(obj, dx4Var, iArr);
        }
    }
}
