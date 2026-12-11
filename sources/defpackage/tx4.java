package defpackage;

import java.util.Arrays;
public final class tx4 {
    public final byte a;
    public final int b;
    public final String c;
    public final vw4 d;
    public vw4[] e;
    public int f;
    public int g = -1;

    public tx4(int i, int i2, String str, vw4 vw4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = vw4Var;
        this.e = new vw4[Math.max(1, i3)];
    }

    public final void a(vw4 vw4Var) {
        if (vw4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        vw4[] vw4VarArr = this.e;
        if (i == vw4VarArr.length) {
            vw4VarArr = (vw4[]) Arrays.copyOf(vw4VarArr, i << 1);
            this.e = vw4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        vw4VarArr[i2] = vw4Var;
    }

    public final sw4 b(boolean z) {
        vw4[] vw4VarArr;
        int i;
        int i2;
        if (z && (i = this.g) > 0 && i < (i2 = this.f)) {
            vw4[] vw4VarArr2 = this.e;
            vw4VarArr = vx4.e(vw4VarArr2, i, vw4VarArr2, i, i2);
        } else {
            int i3 = this.f;
            vw4[] vw4VarArr3 = this.e;
            if (i3 == vw4VarArr3.length) {
                vw4VarArr = vw4VarArr3;
            } else {
                vw4VarArr = (vw4[]) Arrays.copyOf(vw4VarArr3, i3);
            }
        }
        return new sw4(this.a, this.b, this.c, this.d, vw4VarArr);
    }
}
