package defpackage;

import java.util.Arrays;
public final class sm1 extends zx5 implements rm1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final zx5[] g;

    public sm1(String str, int i, int i2, long j, long j2, zx5[] zx5VarArr) {
        super("CHAP");
        boolean z;
        String str2;
        if (i <= i2) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = zx5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                zx5 zx5Var = zx5VarArr[i3];
                if (zx5Var instanceof yod) {
                    yod yodVar = (yod) zx5Var;
                    t06 t06Var = yodVar.c;
                    if (yodVar.a.equals("TIT2") && !t06Var.isEmpty()) {
                        str2 = (String) t06Var.get(0);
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
            new sb6(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = zx5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && sm1.class == obj.getClass()) {
                sm1 sm1Var = (sm1) obj;
                if (this.c == sm1Var.c && this.d == sm1Var.d && this.e == sm1Var.e && this.f == sm1Var.f && this.b.equals(sm1Var.b) && Arrays.equals(this.g, sm1Var.g)) {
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
