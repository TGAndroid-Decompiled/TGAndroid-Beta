package defpackage;

import java.util.Arrays;
public final class m35 {
    public final byte a;
    public final int b;
    public final String c;
    public final o25 d;
    public o25[] e;
    public int f;
    public int g = -1;

    public m35(int i, int i2, String str, o25 o25Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = o25Var;
        this.e = new o25[Math.max(1, i3)];
    }

    public final void a(o25 o25Var) {
        if (o25Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        o25[] o25VarArr = this.e;
        if (i == o25VarArr.length) {
            o25VarArr = (o25[]) Arrays.copyOf(o25VarArr, i << 1);
            this.e = o25VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        o25VarArr[i2] = o25Var;
    }

    public final l25 b(boolean z) {
        o25[] o25VarArr;
        int i;
        int i2;
        if (z && (i = this.g) > 0 && i < (i2 = this.f)) {
            o25[] o25VarArr2 = this.e;
            o25VarArr = o35.e(o25VarArr2, i, o25VarArr2, i, i2);
        } else {
            int i3 = this.f;
            o25[] o25VarArr3 = this.e;
            if (i3 == o25VarArr3.length) {
                o25VarArr = o25VarArr3;
            } else {
                o25VarArr = (o25[]) Arrays.copyOf(o25VarArr3, i3);
            }
        }
        return new l25(this.a, this.b, this.c, this.d, o25VarArr);
    }
}
