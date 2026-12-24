package defpackage;

import java.lang.ref.WeakReference;
public final class i38 implements f38 {
    public final j38 a;
    public final WeakReference b;
    public final int c;

    public i38(j38 j38Var, f38 f38Var) {
        this.a = j38Var;
        this.b = new WeakReference(f38Var);
        this.c = System.identityHashCode(f38Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f38 f38Var = (f38) this.b.get();
        if (f38Var != null) {
            f38Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        f38 f38Var;
        if (this != obj) {
            if ((obj instanceof i38) && (f38Var = (f38) this.b.get()) != null && f38Var == ((i38) obj).b.get()) {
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
