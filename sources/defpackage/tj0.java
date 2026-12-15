package defpackage;

import java.util.Arrays;
public final class tj0 extends es5 {
    public final byte[] b;

    public tj0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && tj0.class == obj.getClass()) {
                tj0 tj0Var = (tj0) obj;
                if (this.a.equals(tj0Var.a) && Arrays.equals(this.b, tj0Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + zu2.h(527, 31, this.a);
    }
}
