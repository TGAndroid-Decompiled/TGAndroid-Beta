package defpackage;

import java.util.concurrent.CountDownLatch;
public final class kl4 {
    public final CountDownLatch a;
    public xz2 b = null;

    public kl4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof kl4) {
                kl4 kl4Var = (kl4) obj;
                if (!this.a.equals(kl4Var.a) || !uu5.a(this.b, kl4Var.b)) {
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
        xz2 xz2Var = this.b;
        if (xz2Var == null) {
            hashCode = 0;
        } else {
            hashCode = xz2Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
