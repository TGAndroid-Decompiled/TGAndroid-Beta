package defpackage;

import java.util.Arrays;
public final class hk0 extends ks5 {
    public final byte[] b;

    public hk0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && hk0.class == obj.getClass()) {
                hk0 hk0Var = (hk0) obj;
                if (this.a.equals(hk0Var.a) && Arrays.equals(this.b, hk0Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + du2.k(527, 31, this.a);
    }
}
