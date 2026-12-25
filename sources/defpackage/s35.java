package defpackage;

import java.lang.ref.WeakReference;
public final class s35 implements u35 {
    public final WeakReference a;
    public final t35 b;

    public s35(WeakReference weakReference, t35 t35Var) {
        this.a = weakReference;
        this.b = t35Var;
    }

    @Override
    public final void a(r35 r35Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            v35.a().c(this);
        } else {
            this.b.a(obj, r35Var, iArr);
        }
    }
}
