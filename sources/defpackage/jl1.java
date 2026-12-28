package defpackage;

import java.util.Arrays;
public final class jl1 extends ks5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final ks5[] f;

    public jl1(String str, boolean z, boolean z2, String[] strArr, ks5[] ks5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = ks5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && jl1.class == obj.getClass()) {
                jl1 jl1Var = (jl1) obj;
                if (this.c == jl1Var.c && this.d == jl1Var.d && this.b.equals(jl1Var.b) && Arrays.equals(this.e, jl1Var.e) && Arrays.equals(this.f, jl1Var.f)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
