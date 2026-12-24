package defpackage;

import java.util.Arrays;
public final class r35 {
    public final byte a;
    public final int b;
    public final String c;
    public final u25 d;
    public u25[] e;
    public int f;
    public int g = -1;

    public r35(int i, int i2, String str, u25 u25Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = u25Var;
        this.e = new u25[Math.max(1, i3)];
    }

    public final void a(u25 u25Var) {
        if (u25Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        u25[] u25VarArr = this.e;
        if (i == u25VarArr.length) {
            u25VarArr = (u25[]) Arrays.copyOf(u25VarArr, i << 1);
            this.e = u25VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        u25VarArr[i2] = u25Var;
    }

    public final r25 b(boolean z) {
        u25[] u25VarArr;
        int i;
        int i2;
        if (z && (i = this.g) > 0 && i < (i2 = this.f)) {
            u25[] u25VarArr2 = this.e;
            u25VarArr = t35.e(u25VarArr2, i, u25VarArr2, i, i2);
        } else {
            int i3 = this.f;
            u25[] u25VarArr3 = this.e;
            if (i3 == u25VarArr3.length) {
                u25VarArr = u25VarArr3;
            } else {
                u25VarArr = (u25[]) Arrays.copyOf(u25VarArr3, i3);
            }
        }
        return new r25(this.a, this.b, this.c, this.d, u25VarArr);
    }
}
