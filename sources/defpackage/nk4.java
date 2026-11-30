package defpackage;

import java.util.concurrent.CountDownLatch;
public final class nk4 {
    public final CountDownLatch a;
    public ez2 b = null;

    public nk4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof nk4) {
                nk4 nk4Var = (nk4) obj;
                if (!this.a.equals(nk4Var.a) || !xt5.a(this.b, nk4Var.b)) {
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
        ez2 ez2Var = this.b;
        if (ez2Var == null) {
            hashCode = 0;
        } else {
            hashCode = ez2Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
