package defpackage;

import java.util.Arrays;
public final class qkc {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public qkc(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qkc.class == obj.getClass()) {
                qkc qkcVar = (qkc) obj;
                if (this.a == qkcVar.a && this.c == qkcVar.c && this.d == qkcVar.d && Arrays.equals(this.b, qkcVar.b)) {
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
