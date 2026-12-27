package defpackage;

import java.util.concurrent.CountDownLatch;
public final class as4 {
    public final CountDownLatch a;
    public j33 b = null;

    public as4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof as4) {
                as4 as4Var = (as4) obj;
                if (!this.a.equals(as4Var.a) || !i46.a(this.b, as4Var.b)) {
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
        j33 j33Var = this.b;
        if (j33Var == null) {
            hashCode = 0;
        } else {
            hashCode = j33Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
