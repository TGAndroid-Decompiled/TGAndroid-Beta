package defpackage;

import java.util.Arrays;
public final class il1 extends ms5 implements hl1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final ms5[] g;

    public il1(String str, int i, int i2, long j, long j2, ms5[] ms5VarArr) {
        super("CHAP");
        boolean z;
        String str2;
        if (i <= i2) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = ms5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                ms5 ms5Var = ms5VarArr[i3];
                if (ms5Var instanceof gje) {
                    gje gjeVar = (gje) ms5Var;
                    fv5 fv5Var = gjeVar.c;
                    if (gjeVar.a.equals("TIT2") && !fv5Var.isEmpty()) {
                        str2 = (String) fv5Var.get(0);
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
            new v56(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = ms5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && il1.class == obj.getClass()) {
                il1 il1Var = (il1) obj;
                if (this.c == il1Var.c && this.d == il1Var.d && this.e == il1Var.e && this.f == il1Var.f && this.b.equals(il1Var.b) && Arrays.equals(this.g, il1Var.g)) {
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
