package defpackage;

import java.lang.ref.WeakReference;
public final class q25 implements s25 {
    public final WeakReference a;
    public final r25 b;

    public q25(WeakReference weakReference, r25 r25Var) {
        this.a = weakReference;
        this.b = r25Var;
    }

    @Override
    public final void a(p25 p25Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            t25.a().c(this);
        } else {
            this.b.c(obj, p25Var, iArr);
        }
    }
}
