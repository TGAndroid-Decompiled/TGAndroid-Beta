package defpackage;

import java.lang.ref.WeakReference;
public final class ty4 implements vy4 {
    public final WeakReference a;
    public final uy4 b;

    public ty4(WeakReference weakReference, uy4 uy4Var) {
        this.a = weakReference;
        this.b = uy4Var;
    }

    @Override
    public final void a(sy4 sy4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            wy4.a().c(this);
        } else {
            this.b.c(obj, sy4Var, iArr);
        }
    }
}
