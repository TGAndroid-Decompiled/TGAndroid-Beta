package defpackage;

import java.util.Arrays;
public final class dx4 {
    public final byte a;
    public final int b;
    public final String c;
    public final fw4 d;
    public fw4[] e;
    public int f;
    public int g = -1;

    public dx4(int i, int i2, String str, fw4 fw4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = fw4Var;
        this.e = new fw4[Math.max(1, i3)];
    }

    public final void a(fw4 fw4Var) {
        if (fw4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        fw4[] fw4VarArr = this.e;
        if (i == fw4VarArr.length) {
            fw4VarArr = (fw4[]) Arrays.copyOf(fw4VarArr, i << 1);
            this.e = fw4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        fw4VarArr[i2] = fw4Var;
    }

    public final cw4 b(boolean z) {
        fw4[] fw4VarArr;
        int i;
        int i2;
        if (z && (i = this.g) > 0 && i < (i2 = this.f)) {
            fw4[] fw4VarArr2 = this.e;
            fw4VarArr = fx4.e(fw4VarArr2, i, fw4VarArr2, i, i2);
        } else {
            int i3 = this.f;
            fw4[] fw4VarArr3 = this.e;
            if (i3 == fw4VarArr3.length) {
                fw4VarArr = fw4VarArr3;
            } else {
                fw4VarArr = (fw4[]) Arrays.copyOf(fw4VarArr3, i3);
            }
        }
        return new cw4(this.a, this.b, this.c, this.d, fw4VarArr);
    }
}
