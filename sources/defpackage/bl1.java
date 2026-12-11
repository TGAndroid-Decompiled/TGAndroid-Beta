package defpackage;

import java.util.Arrays;
public final class bl1 extends jr5 implements al1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final jr5[] g;

    public bl1(String str, int i, int i2, long j, long j2, jr5[] jr5VarArr) {
        super("CHAP");
        boolean z;
        String str2;
        if (i <= i2) {
            z = true;
        } else {
            z = false;
        }
        g5f.f(z);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = jr5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                jr5 jr5Var = jr5VarArr[i3];
                if (jr5Var instanceof stb) {
                    stb stbVar = (stb) jr5Var;
                    bu5 bu5Var = stbVar.c;
                    if (stbVar.a.equals("TIT2") && !bu5Var.isEmpty()) {
                        str2 = (String) bu5Var.get(0);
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
            new m46(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = jr5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bl1.class == obj.getClass()) {
                bl1 bl1Var = (bl1) obj;
                if (this.c == bl1Var.c && this.d == bl1Var.d && this.e == bl1Var.e && this.f == bl1Var.f && this.b.equals(bl1Var.b) && Arrays.equals(this.g, bl1Var.g)) {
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
