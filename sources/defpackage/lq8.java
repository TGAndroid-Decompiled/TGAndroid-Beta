package defpackage;

import java.util.Arrays;
public final class lq8 extends zn5 {
    public final String b;
    public final byte[] c;

    public lq8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && lq8.class == obj.getClass()) {
                lq8 lq8Var = (lq8) obj;
                if (this.b.equals(lq8Var.b) && Arrays.equals(this.c, lq8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ls2.j(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
