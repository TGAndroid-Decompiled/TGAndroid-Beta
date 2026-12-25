package defpackage;

import java.util.Arrays;
public final class e39 extends ey5 {
    public final String b;
    public final byte[] c;

    public e39(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && e39.class == obj.getClass()) {
                e39 e39Var = (e39) obj;
                if (this.b.equals(e39Var.b) && Arrays.equals(this.c, e39Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + yw2.k(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
