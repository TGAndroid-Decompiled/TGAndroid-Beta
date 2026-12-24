package defpackage;

import java.util.Arrays;
public final class el0 extends iy5 {
    public final byte[] b;

    public el0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && el0.class == obj.getClass()) {
                el0 el0Var = (el0) obj;
                if (this.a.equals(el0Var.a) && Arrays.equals(this.b, el0Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + ax2.k(527, 31, this.a);
    }
}
