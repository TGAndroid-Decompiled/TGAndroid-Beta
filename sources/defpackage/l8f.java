package defpackage;

import java.util.Arrays;
public final class l8f {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public l8f(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && l8f.class == obj.getClass()) {
                l8f l8fVar = (l8f) obj;
                if (this.a == l8fVar.a && this.c == l8fVar.c && this.d == l8fVar.d && Arrays.equals(this.b, l8fVar.b)) {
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
