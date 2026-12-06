package defpackage;

import java.util.Arrays;
public final class vt8 extends gq5 {
    public final String b;
    public final byte[] c;

    public vt8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && vt8.class == obj.getClass()) {
                vt8 vt8Var = (vt8) obj;
                if (this.b.equals(vt8Var.b) && Arrays.equals(this.c, vt8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + gu2.i(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
