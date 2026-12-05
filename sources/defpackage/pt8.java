package defpackage;

import java.util.Arrays;
public final class pt8 extends zp5 {
    public final String b;
    public final byte[] c;

    public pt8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && pt8.class == obj.getClass()) {
                pt8 pt8Var = (pt8) obj;
                if (this.b.equals(pt8Var.b) && Arrays.equals(this.c, pt8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + zt2.j(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
