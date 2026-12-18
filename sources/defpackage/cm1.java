package defpackage;

import java.util.Arrays;
public final class cm1 extends bx5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final bx5[] f;

    public cm1(String str, boolean z, boolean z2, String[] strArr, bx5[] bx5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = bx5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && cm1.class == obj.getClass()) {
                cm1 cm1Var = (cm1) obj;
                if (this.c == cm1Var.c && this.d == cm1Var.d && this.b.equals(cm1Var.b) && Arrays.equals(this.e, cm1Var.e) && Arrays.equals(this.f, cm1Var.f)) {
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
