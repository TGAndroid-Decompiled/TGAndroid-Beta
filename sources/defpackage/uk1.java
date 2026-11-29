package defpackage;

import java.util.Arrays;
public final class uk1 extends qn5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final qn5[] f;

    public uk1(String str, boolean z, boolean z2, String[] strArr, qn5[] qn5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = qn5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && uk1.class == obj.getClass()) {
                uk1 uk1Var = (uk1) obj;
                if (this.c == uk1Var.c && this.d == uk1Var.d && this.b.equals(uk1Var.b) && Arrays.equals(this.e, uk1Var.e) && Arrays.equals(this.f, uk1Var.f)) {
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
