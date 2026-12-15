package defpackage;

import java.util.Arrays;
public final class ecc {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public ecc(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ecc.class == obj.getClass()) {
                ecc eccVar = (ecc) obj;
                if (this.a == eccVar.a && this.c == eccVar.c && this.d == eccVar.d && Arrays.equals(this.b, eccVar.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + (this.a * 31)) * 31) + this.c) * 31) + this.d;
    }
}
