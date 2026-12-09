package defpackage;

import java.util.Arrays;
public final class el1 extends kr5 implements dl1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final kr5[] g;

    public el1(String str, int i, int i2, long j, long j2, kr5[] kr5VarArr) {
        super("CHAP");
        boolean z;
        String str2;
        if (i <= i2) {
            z = true;
        } else {
            z = false;
        }
        p5f.f(z);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = kr5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                kr5 kr5Var = kr5VarArr[i3];
                if (kr5Var instanceof xtb) {
                    xtb xtbVar = (xtb) kr5Var;
                    cu5 cu5Var = xtbVar.c;
                    if (xtbVar.a.equals("TIT2") && !cu5Var.isEmpty()) {
                        str2 = (String) cu5Var.get(0);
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
            new p46(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = kr5VarArr;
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
