package defpackage;

import java.util.Arrays;
public final class o9c {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public o9c(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && o9c.class == obj.getClass()) {
                o9c o9cVar = (o9c) obj;
                if (this.a == o9cVar.a && this.c == o9cVar.c && this.d == o9cVar.d && Arrays.equals(this.b, o9cVar.b)) {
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
