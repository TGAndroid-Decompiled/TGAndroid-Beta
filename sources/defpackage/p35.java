package defpackage;

import java.lang.ref.WeakReference;
public final class p35 implements r35 {
    public final WeakReference a;
    public final q35 b;

    public p35(WeakReference weakReference, q35 q35Var) {
        this.a = weakReference;
        this.b = q35Var;
    }

    @Override
    public final void a(o35 o35Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            s35.a().c(this);
        } else {
            this.b.c(obj, o35Var, iArr);
        }
    }
}
