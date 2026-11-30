package defpackage;

import java.lang.ref.WeakReference;
public final class dp7 implements ap7 {
    public final ep7 a;
    public final WeakReference b;
    public final int c;

    public dp7(ep7 ep7Var, ap7 ap7Var) {
        this.a = ep7Var;
        this.b = new WeakReference(ap7Var);
        this.c = System.identityHashCode(ap7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ap7 ap7Var = (ap7) this.b.get();
        if (ap7Var != null) {
            ap7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        ap7 ap7Var;
        if (this != obj) {
            if ((obj instanceof dp7) && (ap7Var = (ap7) this.b.get()) != null && ap7Var == ((dp7) obj).b.get()) {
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
