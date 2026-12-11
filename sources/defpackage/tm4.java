package defpackage;

import java.util.concurrent.CountDownLatch;
public final class tm4 {
    public final CountDownLatch a;
    public x03 b = null;

    public tm4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof tm4) {
                tm4 tm4Var = (tm4) obj;
                if (!this.a.equals(tm4Var.a) || !fx5.a(this.b, tm4Var.b)) {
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
        x03 x03Var = this.b;
        if (x03Var == null) {
            hashCode = 0;
        } else {
            hashCode = x03Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
