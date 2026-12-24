package defpackage;

import java.util.Arrays;
public final class e49 extends iy5 {
    public final String b;
    public final byte[] c;

    public e49(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && e49.class == obj.getClass()) {
                e49 e49Var = (e49) obj;
                if (this.b.equals(e49Var.b) && Arrays.equals(this.c, e49Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ax2.k(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
