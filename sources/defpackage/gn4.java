package defpackage;

import java.util.concurrent.CountDownLatch;
public final class gn4 {
    public final CountDownLatch a;
    public h13 b = null;

    public gn4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gn4) {
                gn4 gn4Var = (gn4) obj;
                if (!this.a.equals(gn4Var.a) || !ry5.a(this.b, gn4Var.b)) {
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
        h13 h13Var = this.b;
        if (h13Var == null) {
            hashCode = 0;
        } else {
            hashCode = h13Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
