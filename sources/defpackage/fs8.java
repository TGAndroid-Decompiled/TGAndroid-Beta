package defpackage;

import java.util.Arrays;
public final class fs8 extends rp5 {
    public final String b;
    public final byte[] c;

    public fs8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && fs8.class == obj.getClass()) {
                fs8 fs8Var = (fs8) obj;
                if (this.b.equals(fs8Var.b) && Arrays.equals(this.c, fs8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + wt2.j(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
