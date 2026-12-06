package defpackage;

import java.util.Arrays;
public final class nj0 extends gq5 {
    public final byte[] b;

    public nj0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && nj0.class == obj.getClass()) {
                nj0 nj0Var = (nj0) obj;
                if (this.a.equals(nj0Var.a) && Arrays.equals(this.b, nj0Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + gu2.i(527, 31, this.a);
    }
}
