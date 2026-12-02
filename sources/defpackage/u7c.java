package defpackage;

import java.util.Arrays;
public final class u7c {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public u7c(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && u7c.class == obj.getClass()) {
                u7c u7cVar = (u7c) obj;
                if (this.a == u7cVar.a && this.c == u7cVar.c && this.d == u7cVar.d && Arrays.equals(this.b, u7cVar.b)) {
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
