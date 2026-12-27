package defpackage;
public final class g05 {
    public final z5e a;
    public a6e d;
    public ci3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public cx4 l;
    public cx4 m;
    public boolean n;
    public final u5e b = new u5e();
    public final te8 c = new te8();
    public final te8 j = new te8(1);
    public final te8 k = new te8();

    public g05(z5e z5eVar, a6e a6eVar, ci3 ci3Var, cx4 cx4Var) {
        this.a = z5eVar;
        this.d = a6eVar;
        this.e = ci3Var;
        this.m = cx4Var;
        if (bbf.e(cx4Var.t)) {
            this.l = cx4Var;
        }
        this.d = a6eVar;
        this.e = ci3Var;
        if (this.l == null) {
            z5eVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i;
        if (!this.n) {
            i = this.d.g[this.f];
        } else if (this.b.j[this.f]) {
            i = 1;
        } else {
            i = 0;
        }
        if (b() != null) {
            return i | 1073741824;
        }
        return i;
    }

    public final t5e b() {
        if (this.n) {
            u5e u5eVar = this.b;
            ci3 ci3Var = u5eVar.a;
            String str = ghe.a;
            int i = ci3Var.a;
            t5e t5eVar = u5eVar.m;
            if (t5eVar == null) {
                t5e[] t5eVarArr = this.d.a.n;
                if (t5eVarArr == null) {
                    t5eVar = null;
                } else {
                    t5eVar = t5eVarArr[i];
                }
            }
            if (t5eVar != null && t5eVar.a) {
                return t5eVar;
            }
        }
        return null;
    }

    public final boolean c() {
        this.f++;
        if (!this.n) {
            return false;
        }
        int i = this.g + 1;
        this.g = i;
        int[] iArr = this.b.g;
        int i2 = this.h;
        if (i != iArr[i2]) {
            return true;
        }
        this.h = i2 + 1;
        this.g = 0;
        return false;
    }

    public final int d(int i, int i2) {
        te8 te8Var;
        boolean z;
        boolean z2;
        int i3;
        t5e b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        u5e u5eVar = this.b;
        if (i4 != 0) {
            te8Var = u5eVar.n;
        } else {
            byte[] bArr = b.e;
            String str = ghe.a;
            int length = bArr.length;
            te8 te8Var2 = this.k;
            te8Var2.L(length, bArr);
            i4 = bArr.length;
            te8Var = te8Var2;
        }
        int i5 = this.f;
        if (u5eVar.k && u5eVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        te8 te8Var3 = this.j;
        byte[] bArr2 = te8Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        te8Var3.N(0);
        z5e z5eVar = this.a;
        z5eVar.b(te8Var3, 1, 1);
        z5eVar.b(te8Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        te8 te8Var4 = this.c;
        if (!z) {
            te8Var4.K(8);
            byte[] bArr3 = te8Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            z5eVar.b(te8Var4, 8, 1);
            return i4 + 9;
        }
        te8 te8Var5 = u5eVar.n;
        int H = te8Var5.H();
        te8Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            te8Var4.K(i6);
            byte[] bArr4 = te8Var4.a;
            te8Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            te8Var4 = te8Var5;
        }
        z5eVar.b(te8Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        u5e u5eVar = this.b;
        u5eVar.d = 0;
        u5eVar.p = 0L;
        u5eVar.q = false;
        u5eVar.k = false;
        u5eVar.o = false;
        u5eVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
