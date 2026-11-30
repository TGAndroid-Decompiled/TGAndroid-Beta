package defpackage;

import java.lang.ref.WeakReference;
public final class kq7 implements hq7 {
    public final lq7 a;
    public final WeakReference b;
    public final int c;

    public kq7(lq7 lq7Var, hq7 hq7Var) {
        this.a = lq7Var;
        this.b = new WeakReference(hq7Var);
        this.c = System.identityHashCode(hq7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hq7 hq7Var = (hq7) this.b.get();
        if (hq7Var != null) {
            hq7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        hq7 hq7Var;
        if (this != obj) {
            if ((obj instanceof kq7) && (hq7Var = (hq7) this.b.get()) != null && hq7Var == ((kq7) obj).b.get()) {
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
