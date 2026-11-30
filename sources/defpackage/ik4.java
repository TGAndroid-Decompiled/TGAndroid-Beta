package defpackage;

import java.util.concurrent.CountDownLatch;
public final class ik4 {
    public final CountDownLatch a;
    public cz2 b = null;

    public ik4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ik4) {
                ik4 ik4Var = (ik4) obj;
                if (!this.a.equals(ik4Var.a) || !us5.a(this.b, ik4Var.b)) {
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
        cz2 cz2Var = this.b;
        if (cz2Var == null) {
            hashCode = 0;
        } else {
            hashCode = cz2Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
