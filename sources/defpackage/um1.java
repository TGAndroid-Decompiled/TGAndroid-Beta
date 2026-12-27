package defpackage;

import java.util.Arrays;
public final class um1 extends zx5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final zx5[] f;

    public um1(String str, boolean z, boolean z2, String[] strArr, zx5[] zx5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = zx5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && um1.class == obj.getClass()) {
                um1 um1Var = (um1) obj;
                if (this.c == um1Var.c && this.d == um1Var.d && this.b.equals(um1Var.b) && Arrays.equals(this.e, um1Var.e) && Arrays.equals(this.f, um1Var.f)) {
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
