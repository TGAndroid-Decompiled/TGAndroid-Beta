package defpackage;

import java.util.Arrays;
public final class uj1 extends vm5 implements tj1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final vm5[] g;

    public uj1(String str, int i, int i2, long j, long j2, vm5[] vm5VarArr) {
        super("CHAP");
        boolean z;
        String str2;
        if (i <= i2) {
            z = true;
        } else {
            z = false;
        }
        yye.f(z);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = vm5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                vm5 vm5Var = vm5VarArr[i3];
                if (vm5Var instanceof ynb) {
                    ynb ynbVar = (ynb) vm5Var;
                    op5 op5Var = ynbVar.c;
                    if (ynbVar.a.equals("TIT2") && !op5Var.isEmpty()) {
                        str2 = (String) op5Var.get(0);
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
            new zz5(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = vm5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && uj1.class == obj.getClass()) {
                uj1 uj1Var = (uj1) obj;
                if (this.c == uj1Var.c && this.d == uj1Var.d && this.e == uj1Var.e && this.f == uj1Var.f && this.b.equals(uj1Var.b) && Arrays.equals(this.g, uj1Var.g)) {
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
