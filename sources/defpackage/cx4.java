package defpackage;

import java.util.Arrays;
public final class cx4 {
    public final byte a;
    public final int b;
    public final String c;
    public final ew4 d;
    public ew4[] e;
    public int f;
    public int g = -1;

    public cx4(int i, int i2, String str, ew4 ew4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = ew4Var;
        this.e = new ew4[Math.max(1, i3)];
    }

    public final void a(ew4 ew4Var) {
        if (ew4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        ew4[] ew4VarArr = this.e;
        if (i == ew4VarArr.length) {
            ew4VarArr = (ew4[]) Arrays.copyOf(ew4VarArr, i << 1);
            this.e = ew4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        ew4VarArr[i2] = ew4Var;
    }

    public final bw4 b(boolean z) {
        ew4[] ew4VarArr;
        int i;
        int i2;
        if (z && (i = this.g) > 0 && i < (i2 = this.f)) {
            ew4[] ew4VarArr2 = this.e;
            ew4VarArr = ex4.e(ew4VarArr2, i, ew4VarArr2, i, i2);
        } else {
            int i3 = this.f;
            ew4[] ew4VarArr3 = this.e;
            if (i3 == ew4VarArr3.length) {
                ew4VarArr = ew4VarArr3;
            } else {
                ew4VarArr = (ew4[]) Arrays.copyOf(ew4VarArr3, i3);
            }
        }
        return new bw4(this.a, this.b, this.c, this.d, ew4VarArr);
    }
}
