package defpackage;

import java.util.concurrent.CountDownLatch;
public final class hn4 {
    public final CountDownLatch a;
    public k13 b = null;

    public hn4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof hn4) {
                hn4 hn4Var = (hn4) obj;
                if (!this.a.equals(hn4Var.a) || !by5.a(this.b, hn4Var.b)) {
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
