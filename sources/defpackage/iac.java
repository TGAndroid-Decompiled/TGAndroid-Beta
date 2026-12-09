package defpackage;

import java.util.Arrays;
public final class iac {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public iac(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && iac.class == obj.getClass()) {
                iac iacVar = (iac) obj;
                if (this.a == iacVar.a && this.c == iacVar.c && this.d == iacVar.d && Arrays.equals(this.b, iacVar.b)) {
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
