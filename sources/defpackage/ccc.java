package defpackage;

import java.util.Arrays;
public final class ccc {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public ccc(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ccc.class == obj.getClass()) {
                ccc cccVar = (ccc) obj;
                if (this.a == cccVar.a && this.c == cccVar.c && this.d == cccVar.d && Arrays.equals(this.b, cccVar.b)) {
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
