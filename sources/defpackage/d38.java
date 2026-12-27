package defpackage;

import java.lang.ref.WeakReference;
public final class d38 implements a38 {
    public final e38 a;
    public final WeakReference b;
    public final int c;

    public d38(e38 e38Var, a38 a38Var) {
        this.a = e38Var;
        this.b = new WeakReference(a38Var);
        this.c = System.identityHashCode(a38Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a38 a38Var = (a38) this.b.get();
        if (a38Var != null) {
            a38Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        a38 a38Var;
        if (this != obj) {
            if ((obj instanceof d38) && (a38Var = (a38) this.b.get()) != null && a38Var == ((d38) obj).b.get()) {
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
