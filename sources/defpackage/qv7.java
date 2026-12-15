package defpackage;

import java.lang.ref.WeakReference;
public final class qv7 implements nv7 {
    public final rv7 a;
    public final WeakReference b;
    public final int c;

    public qv7(rv7 rv7Var, nv7 nv7Var) {
        this.a = rv7Var;
        this.b = new WeakReference(nv7Var);
        this.c = System.identityHashCode(nv7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nv7 nv7Var = (nv7) this.b.get();
        if (nv7Var != null) {
            nv7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        nv7 nv7Var;
        if (this != obj) {
            if ((obj instanceof qv7) && (nv7Var = (nv7) this.b.get()) != null && nv7Var == ((qv7) obj).b.get()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
