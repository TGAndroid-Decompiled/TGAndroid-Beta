package defpackage;

import java.util.Arrays;
public final class gk1 extends wo5 implements fk1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final wo5[] g;

    public gk1(String str, int i, int i2, long j, long j2, wo5[] wo5VarArr) {
        super("CHAP");
        boolean z;
        String str2;
        if (i <= i2) {
            z = true;
        } else {
            z = false;
        }
        y1f.f(z);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = wo5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                wo5 wo5Var = wo5VarArr[i3];
                if (wo5Var instanceof oqb) {
                    oqb oqbVar = (oqb) wo5Var;
                    or5 or5Var = oqbVar.c;
                    if (oqbVar.a.equals("TIT2") && !or5Var.isEmpty()) {
                        str2 = (String) or5Var.get(0);
                        break;
                    }
                }
                i3++;
            } else {
                str2 = null;
                break;
            }
        }
        if (str2 != null) {
            new z16(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = wo5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && gk1.class == obj.getClass()) {
                gk1 gk1Var = (gk1) obj;
                if (this.c == gk1Var.c && this.d == gk1Var.d && this.e == gk1Var.e && this.f == gk1Var.f && this.b.equals(gk1Var.b) && Arrays.equals(this.g, gk1Var.g)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
