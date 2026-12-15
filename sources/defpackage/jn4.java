package defpackage;

import java.util.concurrent.CountDownLatch;
public final class jn4 {
    public final CountDownLatch a;
    public k13 b = null;

    public jn4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof jn4) {
                jn4 jn4Var = (jn4) obj;
                if (!this.a.equals(jn4Var.a) || !dy5.a(this.b, jn4Var.b)) {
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
