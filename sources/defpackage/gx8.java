package defpackage;

import java.util.Arrays;
public final class gx8 extends ms5 {
    public final String b;
    public final byte[] c;

    public gx8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && gx8.class == obj.getClass()) {
                gx8 gx8Var = (gx8) obj;
                if (this.b.equals(gx8Var.b) && Arrays.equals(this.c, gx8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + eu2.k(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
