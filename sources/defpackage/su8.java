package defpackage;

import java.util.Arrays;
public final class su8 extends jr5 {
    public final String b;
    public final byte[] c;

    public su8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && su8.class == obj.getClass()) {
                su8 su8Var = (su8) obj;
                if (this.b.equals(su8Var.b) && Arrays.equals(this.c, su8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ku2.i(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
