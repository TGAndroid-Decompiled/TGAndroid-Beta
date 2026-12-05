package defpackage;

import java.lang.ref.WeakReference;
public final class qt7 implements nt7 {
    public final rt7 a;
    public final WeakReference b;
    public final int c;

    public qt7(rt7 rt7Var, nt7 nt7Var) {
        this.a = rt7Var;
        this.b = new WeakReference(nt7Var);
        this.c = System.identityHashCode(nt7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nt7 nt7Var = (nt7) this.b.get();
        if (nt7Var != null) {
            nt7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        nt7 nt7Var;
        if (this != obj) {
            if ((obj instanceof qt7) && (nt7Var = (nt7) this.b.get()) != null && nt7Var == ((qt7) obj).b.get()) {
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
