package defpackage;

import java.util.Arrays;
public final class ky4 {
    public final byte a;
    public final int b;
    public final String c;
    public final lx4 d;
    public lx4[] e;
    public int f;
    public int g = -1;

    public ky4(int i, int i2, String str, lx4 lx4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = lx4Var;
        this.e = new lx4[Math.max(1, i3)];
    }

    public final void a(lx4 lx4Var) {
        if (lx4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        lx4[] lx4VarArr = this.e;
        if (i == lx4VarArr.length) {
            lx4VarArr = (lx4[]) Arrays.copyOf(lx4VarArr, i << 1);
            this.e = lx4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        lx4VarArr[i2] = lx4Var;
    }

    public final ix4 b(boolean z) {
        lx4[] lx4VarArr;
        int i;
        int i2;
        if (z && (i = this.g) > 0 && i < (i2 = this.f)) {
            lx4[] lx4VarArr2 = this.e;
            lx4VarArr = my4.e(lx4VarArr2, i, lx4VarArr2, i, i2);
        } else {
            int i3 = this.f;
            lx4[] lx4VarArr3 = this.e;
            if (i3 == lx4VarArr3.length) {
                lx4VarArr = lx4VarArr3;
            } else {
                lx4VarArr = (lx4[]) Arrays.copyOf(lx4VarArr3, i3);
            }
        }
        return new ix4(this.a, this.b, this.c, this.d, lx4VarArr);
    }
}
