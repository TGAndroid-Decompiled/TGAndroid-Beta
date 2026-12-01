package defpackage;

import java.util.Arrays;
public final class pr8 extends xo5 {
    public final String b;
    public final byte[] c;

    public pr8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && pr8.class == obj.getClass()) {
                pr8 pr8Var = (pr8) obj;
                if (this.b.equals(pr8Var.b) && Arrays.equals(this.c, pr8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + et2.j(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
