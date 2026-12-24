package defpackage;

import java.lang.ref.WeakReference;
public final class u35 implements w35 {
    public final WeakReference a;
    public final v35 b;

    public u35(WeakReference weakReference, v35 v35Var) {
        this.a = weakReference;
        this.b = v35Var;
    }

    @Override
    public final void a(t35 t35Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            x35.a().c(this);
        } else {
            this.b.c(obj, t35Var, iArr);
        }
    }
}
