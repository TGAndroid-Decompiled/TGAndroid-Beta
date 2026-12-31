package defpackage;

import java.util.Arrays;
public final class bk0 extends fp5 {
    public final byte[] b;

    public bk0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bk0.class == obj.getClass()) {
                bk0 bk0Var = (bk0) obj;
                if (this.a.equals(bk0Var.a) && Arrays.equals(this.b, bk0Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + os2.k(527, 31, this.a);
    }
}
