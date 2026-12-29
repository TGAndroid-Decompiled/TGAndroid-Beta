package defpackage;

import java.lang.ref.WeakReference;
public final class dx7 implements ax7 {
    public final ex7 a;
    public final WeakReference b;
    public final int c;

    public dx7(ex7 ex7Var, ax7 ax7Var) {
        this.a = ex7Var;
        this.b = new WeakReference(ax7Var);
        this.c = System.identityHashCode(ax7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ax7 ax7Var = (ax7) this.b.get();
        if (ax7Var != null) {
            ax7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        ax7 ax7Var;
        if (this != obj) {
            if ((obj instanceof dx7) && (ax7Var = (ax7) this.b.get()) != null && ax7Var == ((dx7) obj).b.get()) {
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
