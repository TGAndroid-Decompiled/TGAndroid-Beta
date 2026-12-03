package defpackage;

import java.lang.ref.WeakReference;
public final class cs7 implements zr7 {
    public final ds7 a;
    public final WeakReference b;
    public final int c;

    public cs7(ds7 ds7Var, zr7 zr7Var) {
        this.a = ds7Var;
        this.b = new WeakReference(zr7Var);
        this.c = System.identityHashCode(zr7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zr7 zr7Var = (zr7) this.b.get();
        if (zr7Var != null) {
            zr7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        zr7 zr7Var;
        if (this != obj) {
            if ((obj instanceof cs7) && (zr7Var = (zr7) this.b.get()) != null && zr7Var == ((cs7) obj).b.get()) {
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
