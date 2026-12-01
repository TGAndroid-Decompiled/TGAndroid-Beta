package defpackage;

import java.lang.ref.WeakReference;
public final class jr7 implements gr7 {
    public final kr7 a;
    public final WeakReference b;
    public final int c;

    public jr7(kr7 kr7Var, gr7 gr7Var) {
        this.a = kr7Var;
        this.b = new WeakReference(gr7Var);
        this.c = System.identityHashCode(gr7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gr7 gr7Var = (gr7) this.b.get();
        if (gr7Var != null) {
            gr7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        gr7 gr7Var;
        if (this != obj) {
            if ((obj instanceof jr7) && (gr7Var = (gr7) this.b.get()) != null && gr7Var == ((jr7) obj).b.get()) {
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
