package defpackage;

import java.util.Arrays;
public final class rk1 extends fp5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final fp5[] f;

    public rk1(String str, boolean z, boolean z2, String[] strArr, fp5[] fp5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = fp5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && rk1.class == obj.getClass()) {
                rk1 rk1Var = (rk1) obj;
                if (this.c == rk1Var.c && this.d == rk1Var.d && this.b.equals(rk1Var.b) && Arrays.equals(this.e, rk1Var.e) && Arrays.equals(this.f, rk1Var.f)) {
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
