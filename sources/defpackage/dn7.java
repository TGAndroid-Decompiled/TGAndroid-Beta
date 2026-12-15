package defpackage;

import java.util.Arrays;
public final class dn7 extends hs5 {
    public final int b;
    public final int c;
    public final int d;
    public final int[] e;
    public final int[] f;

    public dn7(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = iArr;
        this.f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && dn7.class == obj.getClass()) {
                dn7 dn7Var = (dn7) obj;
                if (this.b == dn7Var.b && this.c == dn7Var.c && this.d == dn7Var.d && Arrays.equals(this.e, dn7Var.e) && Arrays.equals(this.f, dn7Var.f)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.e);
        return Arrays.hashCode(this.f) + ((hashCode + ((((((527 + this.b) * 31) + this.c) * 31) + this.d) * 31)) * 31);
    }
}
