package defpackage;

import java.util.Arrays;
public final class t7c {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public t7c(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && t7c.class == obj.getClass()) {
                t7c t7cVar = (t7c) obj;
                if (this.a == t7cVar.a && this.c == t7cVar.c && this.d == t7cVar.d && Arrays.equals(this.b, t7cVar.b)) {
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
