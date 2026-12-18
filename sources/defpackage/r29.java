package defpackage;

import java.util.Arrays;
public final class r29 extends bx5 {
    public final String b;
    public final byte[] c;

    public r29(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && r29.class == obj.getClass()) {
                r29 r29Var = (r29) obj;
                if (this.b.equals(r29Var.b) && Arrays.equals(this.c, r29Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + xv2.k(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
