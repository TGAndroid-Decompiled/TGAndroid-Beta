package defpackage;

import java.util.Arrays;
public final class qy4 {
    public final byte a;
    public final int b;
    public final String c;
    public final sx4 d;
    public sx4[] e;
    public int f;
    public int g = -1;

    public qy4(int i, int i2, String str, sx4 sx4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = sx4Var;
        this.e = new sx4[Math.max(1, i3)];
    }

    public final void a(sx4 sx4Var) {
        if (sx4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        sx4[] sx4VarArr = this.e;
        if (i == sx4VarArr.length) {
            sx4VarArr = (sx4[]) Arrays.copyOf(sx4VarArr, i << 1);
            this.e = sx4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        sx4VarArr[i2] = sx4Var;
    }

    public final px4 b(boolean z) {
        sx4[] sx4VarArr;
        int i;
        int i2;
        if (z && (i = this.g) > 0 && i < (i2 = this.f)) {
            sx4[] sx4VarArr2 = this.e;
            sx4VarArr = sy4.e(sx4VarArr2, i, sx4VarArr2, i, i2);
        } else {
            int i3 = this.f;
            sx4[] sx4VarArr3 = this.e;
            if (i3 == sx4VarArr3.length) {
                sx4VarArr = sx4VarArr3;
            } else {
                sx4VarArr = (sx4[]) Arrays.copyOf(sx4VarArr3, i3);
            }
        }
        return new px4(this.a, this.b, this.c, this.d, sx4VarArr);
    }
}
