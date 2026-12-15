package defpackage;

import java.util.Arrays;
public final class el1 extends gs5 implements dl1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final gs5[] g;

    public el1(String str, int i, int i2, long j, long j2, gs5[] gs5VarArr) {
        super("CHAP");
        boolean z;
        String str2;
        if (i <= i2) {
            z = true;
        } else {
            z = false;
        }
        k7f.f(z);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = gs5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                gs5 gs5Var = gs5VarArr[i3];
                if (gs5Var instanceof nvb) {
                    nvb nvbVar = (nvb) gs5Var;
                    yu5 yu5Var = nvbVar.c;
                    if (nvbVar.a.equals("TIT2") && !yu5Var.isEmpty()) {
                        str2 = (String) yu5Var.get(0);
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
            new k56(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = gs5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && el1.class == obj.getClass()) {
                el1 el1Var = (el1) obj;
                if (this.c == el1Var.c && this.d == el1Var.d && this.e == el1Var.e && this.f == el1Var.f && this.b.equals(el1Var.b) && Arrays.equals(this.g, el1Var.g)) {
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
