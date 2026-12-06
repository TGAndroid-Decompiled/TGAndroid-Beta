package defpackage;

import java.util.concurrent.CountDownLatch;
public final class qm4 {
    public final CountDownLatch a;
    public v03 b = null;

    public qm4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qm4) {
                qm4 qm4Var = (qm4) obj;
                if (!this.a.equals(qm4Var.a) || !dw5.a(this.b, qm4Var.b)) {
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
        v03 v03Var = this.b;
        if (v03Var == null) {
            hashCode = 0;
        } else {
            hashCode = v03Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
