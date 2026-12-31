package defpackage;

import java.util.Arrays;
public final class hs8 extends fp5 {
    public final String b;
    public final byte[] c;

    public hs8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && hs8.class == obj.getClass()) {
                hs8 hs8Var = (hs8) obj;
                if (this.b.equals(hs8Var.b) && Arrays.equals(this.c, hs8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + os2.k(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
