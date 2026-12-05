package defpackage;

import java.lang.ref.WeakReference;
public final class ox4 implements qx4 {
    public final WeakReference a;
    public final px4 b;

    public ox4(WeakReference weakReference, px4 px4Var) {
        this.a = weakReference;
        this.b = px4Var;
    }

    @Override
    public final void a(nx4 nx4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            rx4.a().c(this);
        } else {
            this.b.b(obj, nx4Var, iArr);
        }
    }
}
