package defpackage;

import java.util.concurrent.CountDownLatch;
public final class is4 {
    public final CountDownLatch a;
    public r33 b = null;

    public is4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof is4) {
                is4 is4Var = (is4) obj;
                if (!this.a.equals(is4Var.a) || !q46.a(this.b, is4Var.b)) {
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
        r33 r33Var = this.b;
        if (r33Var == null) {
            hashCode = 0;
        } else {
            hashCode = r33Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
