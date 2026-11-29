package defpackage;

import java.util.concurrent.CountDownLatch;
public final class qk4 {
    public final CountDownLatch a;
    public zz2 b = null;

    public qk4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qk4) {
                qk4 qk4Var = (qk4) obj;
                if (!this.a.equals(qk4Var.a) || !pt5.a(this.b, qk4Var.b)) {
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
        zz2 zz2Var = this.b;
        if (zz2Var == null) {
            hashCode = 0;
        } else {
            hashCode = zz2Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
