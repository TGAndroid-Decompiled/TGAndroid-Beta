package defpackage;

import java.lang.ref.WeakReference;
public final class tv7 implements qv7 {
    public final uv7 a;
    public final WeakReference b;
    public final int c;

    public tv7(uv7 uv7Var, qv7 qv7Var) {
        this.a = uv7Var;
        this.b = new WeakReference(qv7Var);
        this.c = System.identityHashCode(qv7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qv7 qv7Var = (qv7) this.b.get();
        if (qv7Var != null) {
            qv7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        qv7 qv7Var;
        if (this != obj) {
            if ((obj instanceof tv7) && (qv7Var = (qv7) this.b.get()) != null && qv7Var == ((tv7) obj).b.get()) {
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
