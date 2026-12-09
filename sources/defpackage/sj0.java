package defpackage;

import java.util.Arrays;
public final class sj0 extends kr5 {
    public final byte[] b;

    public sj0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && sj0.class == obj.getClass()) {
                sj0 sj0Var = (sj0) obj;
                if (this.a.equals(sj0Var.a) && Arrays.equals(this.b, sj0Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + lu2.i(527, 31, this.a);
    }
}
