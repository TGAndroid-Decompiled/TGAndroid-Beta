package defpackage;

import java.util.concurrent.CountDownLatch;
public final class gs4 {
    public final CountDownLatch a;
    public p33 b = null;

    public gs4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gs4) {
                gs4 gs4Var = (gs4) obj;
                if (!this.a.equals(gs4Var.a) || !n46.a(this.b, gs4Var.b)) {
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
        p33 p33Var = this.b;
        if (p33Var == null) {
            hashCode = 0;
        } else {
            hashCode = p33Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
