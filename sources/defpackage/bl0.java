package defpackage;

import java.util.Arrays;
public final class bl0 extends zx5 {
    public final byte[] b;

    public bl0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bl0.class == obj.getClass()) {
                bl0 bl0Var = (bl0) obj;
                if (this.a.equals(bl0Var.a) && Arrays.equals(this.b, bl0Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + sw2.k(527, 31, this.a);
    }
}
