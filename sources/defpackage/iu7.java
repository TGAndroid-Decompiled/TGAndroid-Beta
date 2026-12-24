package defpackage;

import java.util.Arrays;
public final class iu7 extends iy5 {
    public final int b;
    public final int c;
    public final int d;
    public final int[] e;
    public final int[] f;

    public iu7(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = iArr;
        this.f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && iu7.class == obj.getClass()) {
                iu7 iu7Var = (iu7) obj;
                if (this.b == iu7Var.b && this.c == iu7Var.c && this.d == iu7Var.d && Arrays.equals(this.e, iu7Var.e) && Arrays.equals(this.f, iu7Var.f)) {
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
