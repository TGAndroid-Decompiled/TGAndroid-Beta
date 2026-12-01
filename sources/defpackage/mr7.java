package defpackage;

import java.lang.ref.WeakReference;
public final class mr7 implements jr7 {
    public final nr7 a;
    public final WeakReference b;
    public final int c;

    public mr7(nr7 nr7Var, jr7 jr7Var) {
        this.a = nr7Var;
        this.b = new WeakReference(jr7Var);
        this.c = System.identityHashCode(jr7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jr7 jr7Var = (jr7) this.b.get();
        if (jr7Var != null) {
            jr7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        jr7 jr7Var;
        if (this != obj) {
            if ((obj instanceof mr7) && (jr7Var = (jr7) this.b.get()) != null && jr7Var == ((mr7) obj).b.get()) {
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
