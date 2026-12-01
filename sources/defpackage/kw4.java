package defpackage;

import java.lang.ref.WeakReference;
public final class kw4 implements mw4 {
    public final WeakReference a;
    public final lw4 b;

    public kw4(WeakReference weakReference, lw4 lw4Var) {
        this.a = weakReference;
        this.b = lw4Var;
    }

    @Override
    public final void a(jw4 jw4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            nw4.a().c(this);
        } else {
            this.b.b(obj, jw4Var, iArr);
        }
    }
}
