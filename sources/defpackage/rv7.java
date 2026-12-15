package defpackage;

import java.lang.ref.WeakReference;
public final class rv7 implements ov7 {
    public final sv7 a;
    public final WeakReference b;
    public final int c;

    public rv7(sv7 sv7Var, ov7 ov7Var) {
        this.a = sv7Var;
        this.b = new WeakReference(ov7Var);
        this.c = System.identityHashCode(ov7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ov7 ov7Var = (ov7) this.b.get();
        if (ov7Var != null) {
            ov7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        ov7 ov7Var;
        if (this != obj) {
            if ((obj instanceof rv7) && (ov7Var = (ov7) this.b.get()) != null && ov7Var == ((rv7) obj).b.get()) {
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
