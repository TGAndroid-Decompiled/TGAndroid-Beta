package defpackage;

import java.util.concurrent.CountDownLatch;
public final class cr4 {
    public final CountDownLatch a;
    public p23 b = null;

    public cr4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof cr4) {
                cr4 cr4Var = (cr4) obj;
                if (!this.a.equals(cr4Var.a) || !j36.a(this.b, cr4Var.b)) {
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
        p23 p23Var = this.b;
        if (p23Var == null) {
            hashCode = 0;
        } else {
            hashCode = p23Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
