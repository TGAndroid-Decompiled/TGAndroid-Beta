package defpackage;

import java.util.Arrays;
public final class i9c {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public i9c(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && i9c.class == obj.getClass()) {
                i9c i9cVar = (i9c) obj;
                if (this.a == i9cVar.a && this.c == i9cVar.c && this.d == i9cVar.d && Arrays.equals(this.b, i9cVar.b)) {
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
