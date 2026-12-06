package defpackage;

import java.util.Arrays;
public final class bl1 extends gq5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final gq5[] f;

    public bl1(String str, boolean z, boolean z2, String[] strArr, gq5[] gq5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = gq5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bl1.class == obj.getClass()) {
                bl1 bl1Var = (bl1) obj;
                if (this.c == bl1Var.c && this.d == bl1Var.d && this.b.equals(bl1Var.b) && Arrays.equals(this.e, bl1Var.e) && Arrays.equals(this.f, bl1Var.f)) {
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
