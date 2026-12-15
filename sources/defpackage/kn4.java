package defpackage;

import java.util.concurrent.CountDownLatch;
public final class kn4 {
    public final CountDownLatch a;
    public k13 b = null;

    public kn4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof kn4) {
                kn4 kn4Var = (kn4) obj;
                if (!this.a.equals(kn4Var.a) || !gy5.a(this.b, kn4Var.b)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        k13 k13Var = this.b;
        if (k13Var == null) {
            hashCode = 0;
        } else {
            hashCode = k13Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
