package defpackage;

import java.util.Arrays;
public final class jl7 extends gq5 {
    public final int b;
    public final int c;
    public final int d;
    public final int[] e;
    public final int[] f;

    public jl7(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = iArr;
        this.f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && jl7.class == obj.getClass()) {
                jl7 jl7Var = (jl7) obj;
                if (this.b == jl7Var.b && this.c == jl7Var.c && this.d == jl7Var.d && Arrays.equals(this.e, jl7Var.e) && Arrays.equals(this.f, jl7Var.f)) {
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
