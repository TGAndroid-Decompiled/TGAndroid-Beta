package defpackage;

import java.util.Arrays;
public final class p35 {
    public final byte a;
    public final int b;
    public final String c;
    public final s25 d;
    public s25[] e;
    public int f;
    public int g = -1;

    public p35(int i, int i2, String str, s25 s25Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = s25Var;
        this.e = new s25[Math.max(1, i3)];
    }

    public final void a(s25 s25Var) {
        if (s25Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        s25[] s25VarArr = this.e;
        if (i == s25VarArr.length) {
            s25VarArr = (s25[]) Arrays.copyOf(s25VarArr, i << 1);
            this.e = s25VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        s25VarArr[i2] = s25Var;
    }

    public final p25 b(boolean z) {
        s25[] s25VarArr;
        int i;
        int i2;
        if (z && (i = this.g) > 0 && i < (i2 = this.f)) {
            s25[] s25VarArr2 = this.e;
            s25VarArr = r35.e(s25VarArr2, i, s25VarArr2, i, i2);
        } else {
            int i3 = this.f;
            s25[] s25VarArr3 = this.e;
            if (i3 == s25VarArr3.length) {
                s25VarArr = s25VarArr3;
            } else {
                s25VarArr = (s25[]) Arrays.copyOf(s25VarArr3, i3);
            }
        }
        return new p25(this.a, this.b, this.c, this.d, s25VarArr);
    }
}
