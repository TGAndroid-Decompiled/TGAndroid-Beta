package defpackage;

import java.util.Arrays;
public final class b7c {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public b7c(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && b7c.class == obj.getClass()) {
                b7c b7cVar = (b7c) obj;
                if (this.a == b7cVar.a && this.c == b7cVar.c && this.d == b7cVar.d && Arrays.equals(this.b, b7cVar.b)) {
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
