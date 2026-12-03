package defpackage;

import java.util.Arrays;
public final class uk1 extends sp5 implements tk1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final sp5[] g;

    public uk1(String str, int i, int i2, long j, long j2, sp5[] sp5VarArr) {
        super("CHAP");
        boolean z;
        String str2;
        if (i <= i2) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = sp5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                sp5 sp5Var = sp5VarArr[i3];
                if (sp5Var instanceof hrb) {
                    hrb hrbVar = (hrb) sp5Var;
                    ks5 ks5Var = hrbVar.c;
                    if (hrbVar.a.equals("TIT2") && !ks5Var.isEmpty()) {
                        str2 = (String) ks5Var.get(0);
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
            new v26(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = sp5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && uk1.class == obj.getClass()) {
                uk1 uk1Var = (uk1) obj;
                if (this.c == uk1Var.c && this.d == uk1Var.d && this.e == uk1Var.e && this.f == uk1Var.f && this.b.equals(uk1Var.b) && Arrays.equals(this.g, uk1Var.g)) {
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
