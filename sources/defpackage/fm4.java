package defpackage;

import java.util.concurrent.CountDownLatch;
public final class fm4 {
    public final CountDownLatch a;
    public r03 b = null;

    public fm4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fm4) {
                fm4 fm4Var = (fm4) obj;
                if (!this.a.equals(fm4Var.a) || !qv5.a(this.b, fm4Var.b)) {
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
        r03 r03Var = this.b;
        if (r03Var == null) {
            hashCode = 0;
        } else {
            hashCode = r03Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
