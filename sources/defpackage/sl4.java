package defpackage;

import java.util.concurrent.CountDownLatch;
public final class sl4 {
    public final CountDownLatch a;
    public bz2 b = null;

    public sl4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof sl4) {
                sl4 sl4Var = (sl4) obj;
                if (!this.a.equals(sl4Var.a) || !lv5.a(this.b, sl4Var.b)) {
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
        bz2 bz2Var = this.b;
        if (bz2Var == null) {
            hashCode = 0;
        } else {
            hashCode = bz2Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
