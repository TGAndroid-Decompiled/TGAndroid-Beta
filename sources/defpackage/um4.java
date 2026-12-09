package defpackage;

import java.util.concurrent.CountDownLatch;
public final class um4 {
    public final CountDownLatch a;
    public a13 b = null;

    public um4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof um4) {
                um4 um4Var = (um4) obj;
                if (!this.a.equals(um4Var.a) || !hx5.a(this.b, um4Var.b)) {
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
        a13 a13Var = this.b;
        if (a13Var == null) {
            hashCode = 0;
        } else {
            hashCode = a13Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
