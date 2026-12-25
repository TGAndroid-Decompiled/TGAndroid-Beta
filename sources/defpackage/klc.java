package defpackage;

import java.util.Arrays;
public final class klc {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public klc(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && klc.class == obj.getClass()) {
                klc klcVar = (klc) obj;
                if (this.a == klcVar.a && this.c == klcVar.c && this.d == klcVar.d && Arrays.equals(this.b, klcVar.b)) {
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
