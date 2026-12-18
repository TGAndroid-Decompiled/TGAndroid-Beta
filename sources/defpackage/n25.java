package defpackage;

import java.util.Arrays;
public final class n25 {
    public final byte a;
    public final int b;
    public final String c;
    public final q15 d;
    public q15[] e;
    public int f;
    public int g = -1;

    public n25(int i, int i2, String str, q15 q15Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = q15Var;
        this.e = new q15[Math.max(1, i3)];
    }

    public final void a(q15 q15Var) {
        if (q15Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        q15[] q15VarArr = this.e;
        if (i == q15VarArr.length) {
            q15VarArr = (q15[]) Arrays.copyOf(q15VarArr, i << 1);
            this.e = q15VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        q15VarArr[i2] = q15Var;
    }

    public final n15 b(boolean z) {
        q15[] q15VarArr;
        int i;
        int i2;
        if (z && (i = this.g) > 0 && i < (i2 = this.f)) {
            q15[] q15VarArr2 = this.e;
            q15VarArr = p25.e(q15VarArr2, i, q15VarArr2, i, i2);
        } else {
            int i3 = this.f;
            q15[] q15VarArr3 = this.e;
            if (i3 == q15VarArr3.length) {
                q15VarArr = q15VarArr3;
            } else {
                q15VarArr = (q15[]) Arrays.copyOf(q15VarArr3, i3);
            }
        }
        return new n15(this.a, this.b, this.c, this.d, q15VarArr);
    }
}
