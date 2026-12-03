package defpackage;

import java.util.Arrays;
public final class hj0 extends qp5 {
    public final byte[] b;

    public hj0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && hj0.class == obj.getClass()) {
                hj0 hj0Var = (hj0) obj;
                if (this.a.equals(hj0Var.a) && Arrays.equals(this.b, hj0Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + wt2.j(527, 31, this.a);
    }
}
