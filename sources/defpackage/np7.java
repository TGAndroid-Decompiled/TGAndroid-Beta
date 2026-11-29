package defpackage;

import java.lang.ref.WeakReference;
public final class np7 implements kp7 {
    public final op7 a;
    public final WeakReference b;
    public final int c;

    public np7(op7 op7Var, kp7 kp7Var) {
        this.a = op7Var;
        this.b = new WeakReference(kp7Var);
        this.c = System.identityHashCode(kp7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kp7 kp7Var = (kp7) this.b.get();
        if (kp7Var != null) {
            kp7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        kp7 kp7Var;
        if (this != obj) {
            if ((obj instanceof np7) && (kp7Var = (kp7) this.b.get()) != null && kp7Var == ((np7) obj).b.get()) {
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
