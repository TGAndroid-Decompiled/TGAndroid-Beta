package defpackage;

import java.lang.ref.WeakReference;
public final class cv7 implements zu7 {
    public final dv7 a;
    public final WeakReference b;
    public final int c;

    public cv7(dv7 dv7Var, zu7 zu7Var) {
        this.a = dv7Var;
        this.b = new WeakReference(zu7Var);
        this.c = System.identityHashCode(zu7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zu7 zu7Var = (zu7) this.b.get();
        if (zu7Var != null) {
            zu7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        zu7 zu7Var;
        if (this != obj) {
            if ((obj instanceof cv7) && (zu7Var = (zu7) this.b.get()) != null && zu7Var == ((cv7) obj).b.get()) {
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
