package defpackage;

import java.lang.ref.WeakReference;
public final class ds7 implements as7 {
    public final es7 a;
    public final WeakReference b;
    public final int c;

    public ds7(es7 es7Var, as7 as7Var) {
        this.a = es7Var;
        this.b = new WeakReference(as7Var);
        this.c = System.identityHashCode(as7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        as7 as7Var = (as7) this.b.get();
        if (as7Var != null) {
            as7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        as7 as7Var;
        if (this != obj) {
            if ((obj instanceof ds7) && (as7Var = (as7) this.b.get()) != null && as7Var == ((ds7) obj).b.get()) {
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
