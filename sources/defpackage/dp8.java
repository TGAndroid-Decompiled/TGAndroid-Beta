package defpackage;

import java.util.Arrays;
public final class dp8 extends vm5 {
    public final String b;
    public final byte[] c;

    public dp8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && dp8.class == obj.getClass()) {
                dp8 dp8Var = (dp8) obj;
                if (this.b.equals(dp8Var.b) && Arrays.equals(this.c, dp8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ks2.j(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
