package defpackage;

import java.util.Arrays;
public final class hl1 extends ks5 implements gl1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final ks5[] g;

    public hl1(String str, int i, int i2, long j, long j2, ks5[] ks5VarArr) {
        super("CHAP");
        boolean z;
        String str2;
        if (i <= i2) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = ks5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                ks5 ks5Var = ks5VarArr[i3];
                if (ks5Var instanceof kge) {
                    kge kgeVar = (kge) ks5Var;
                    dv5 dv5Var = kgeVar.c;
                    if (kgeVar.a.equals("TIT2") && !dv5Var.isEmpty()) {
                        str2 = (String) dv5Var.get(0);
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
            new u56(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = ks5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && hl1.class == obj.getClass()) {
                hl1 hl1Var = (hl1) obj;
                if (this.c == hl1Var.c && this.d == hl1Var.d && this.e == hl1Var.e && this.f == hl1Var.f && this.b.equals(hl1Var.b) && Arrays.equals(this.g, hl1Var.g)) {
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
