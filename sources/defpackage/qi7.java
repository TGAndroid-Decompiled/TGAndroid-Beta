package defpackage;

import java.util.Arrays;
public final class qi7 extends qn5 {
    public final int b;
    public final int c;
    public final int d;
    public final int[] e;
    public final int[] f;

    public qi7(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = iArr;
        this.f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qi7.class == obj.getClass()) {
                qi7 qi7Var = (qi7) obj;
                if (this.b == qi7Var.b && this.c == qi7Var.c && this.d == qi7Var.d && Arrays.equals(this.e, qi7Var.e) && Arrays.equals(this.f, qi7Var.f)) {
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
