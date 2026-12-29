package defpackage;

import java.util.concurrent.CountDownLatch;
public final class fo4 {
    public final CountDownLatch a;
    public q03 b = null;

    public fo4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fo4) {
                fo4 fo4Var = (fo4) obj;
                if (!this.a.equals(fo4Var.a) || !vy5.a(this.b, fo4Var.b)) {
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
        q03 q03Var = this.b;
        if (q03Var == null) {
            hashCode = 0;
        } else {
            hashCode = q03Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
