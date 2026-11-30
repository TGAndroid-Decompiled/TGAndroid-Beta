package defpackage;

import java.util.Arrays;
public final class n4c {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public n4c(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && n4c.class == obj.getClass()) {
                n4c n4cVar = (n4c) obj;
                if (this.a == n4cVar.a && this.c == n4cVar.c && this.d == n4cVar.d && Arrays.equals(this.b, n4cVar.b)) {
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
