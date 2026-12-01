package defpackage;

import java.lang.ref.WeakReference;
public final class lw4 implements nw4 {
    public final WeakReference a;
    public final mw4 b;

    public lw4(WeakReference weakReference, mw4 mw4Var) {
        this.a = weakReference;
        this.b = mw4Var;
    }

    @Override
    public final void a(kw4 kw4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            ow4.a().c(this);
        } else {
            this.b.d(obj, kw4Var, iArr);
        }
    }
}
