package defpackage;

import java.util.Arrays;
public final class jj0 extends qn5 {
    public final byte[] b;

    public jj0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && jj0.class == obj.getClass()) {
                jj0 jj0Var = (jj0) obj;
                if (this.a.equals(jj0Var.a) && Arrays.equals(this.b, jj0Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + ht2.j(527, 31, this.a);
    }
}
