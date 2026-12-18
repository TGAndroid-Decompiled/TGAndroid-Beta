package defpackage;

import java.util.Arrays;
public final class ek0 extends bx5 {
    public final byte[] b;

    public ek0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ek0.class == obj.getClass()) {
                ek0 ek0Var = (ek0) obj;
                if (this.a.equals(ek0Var.a) && Arrays.equals(this.b, ek0Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + xv2.k(527, 31, this.a);
    }
}
