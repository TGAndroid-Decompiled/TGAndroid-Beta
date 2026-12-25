package defpackage;

import java.lang.ref.WeakReference;
public final class u28 implements r28 {
    public final v28 a;
    public final WeakReference b;
    public final int c;

    public u28(v28 v28Var, r28 r28Var) {
        this.a = v28Var;
        this.b = new WeakReference(r28Var);
        this.c = System.identityHashCode(r28Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        r28 r28Var = (r28) this.b.get();
        if (r28Var != null) {
            r28Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        r28 r28Var;
        if (this != obj) {
            if ((obj instanceof u28) && (r28Var = (r28) this.b.get()) != null && r28Var == ((u28) obj).b.get()) {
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
