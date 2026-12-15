package defpackage;

import java.util.Arrays;
public final class fn7 extends js5 {
    public final int b;
    public final int c;
    public final int d;
    public final int[] e;
    public final int[] f;

    public fn7(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = iArr;
        this.f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && fn7.class == obj.getClass()) {
                fn7 fn7Var = (fn7) obj;
                if (this.b == fn7Var.b && this.c == fn7Var.c && this.d == fn7Var.d && Arrays.equals(this.e, fn7Var.e) && Arrays.equals(this.f, fn7Var.f)) {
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
