package defpackage;

import java.util.Arrays;
public final class d0f {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public d0f(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && d0f.class == obj.getClass()) {
                d0f d0fVar = (d0f) obj;
                if (this.a == d0fVar.a && this.c == d0fVar.c && this.d == d0fVar.d && Arrays.equals(this.b, d0fVar.b)) {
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
