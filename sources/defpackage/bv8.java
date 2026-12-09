package defpackage;

import java.util.Arrays;
public final class bv8 extends kr5 {
    public final String b;
    public final byte[] c;

    public bv8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bv8.class == obj.getClass()) {
                bv8 bv8Var = (bv8) obj;
                if (this.b.equals(bv8Var.b) && Arrays.equals(this.c, bv8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + lu2.i(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
