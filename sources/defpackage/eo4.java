package defpackage;

import java.util.concurrent.CountDownLatch;
public final class eo4 {
    public final CountDownLatch a;
    public o03 b = null;

    public eo4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof eo4) {
                eo4 eo4Var = (eo4) obj;
                if (!this.a.equals(eo4Var.a) || !uy5.a(this.b, eo4Var.b)) {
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
        o03 o03Var = this.b;
        if (o03Var == null) {
            hashCode = 0;
        } else {
            hashCode = o03Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
