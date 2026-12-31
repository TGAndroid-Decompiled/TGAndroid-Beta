package defpackage;

import java.util.Arrays;
public final class pk1 extends fp5 implements ok1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final fp5[] g;

    public pk1(String str, int i, int i2, long j, long j2, fp5[] fp5VarArr) {
        super("CHAP");
        boolean z;
        String str2;
        if (i <= i2) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = fp5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                fp5 fp5Var = fp5VarArr[i3];
                if (fp5Var instanceof ise) {
                    ise iseVar = (ise) fp5Var;
                    vr5 vr5Var = iseVar.c;
                    if (iseVar.a.equals("TIT2") && !vr5Var.isEmpty()) {
                        str2 = (String) vr5Var.get(0);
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
            new k26(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = fp5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && pk1.class == obj.getClass()) {
                pk1 pk1Var = (pk1) obj;
                if (this.c == pk1Var.c && this.d == pk1Var.d && this.e == pk1Var.e && this.f == pk1Var.f && this.b.equals(pk1Var.b) && Arrays.equals(this.g, pk1Var.g)) {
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
