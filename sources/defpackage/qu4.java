package defpackage;
public final class qu4 {
    public final jac a;
    public kac d;
    public ze3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public ur4 l;
    public ur4 m;
    public boolean n;
    public final eac b = new eac();
    public final z58 c = new z58();
    public final z58 j = new z58(1);
    public final z58 k = new z58();

    public qu4(jac jacVar, kac kacVar, ze3 ze3Var, ur4 ur4Var) {
        this.a = jacVar;
        this.d = kacVar;
        this.e = ze3Var;
        this.m = ur4Var;
        if (xcd.e(ur4Var.t)) {
            this.l = ur4Var;
        }
        this.d = kacVar;
        this.e = ze3Var;
        if (this.l == null) {
            jacVar.g(this.m);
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

    public final dac b() {
        if (this.n) {
            eac eacVar = this.b;
            ze3 ze3Var = eacVar.a;
            String str = wkc.a;
            int i = ze3Var.a;
            dac dacVar = eacVar.m;
            if (dacVar == null) {
                dac[] dacVarArr = this.d.a.n;
                if (dacVarArr == null) {
                    dacVar = null;
                } else {
                    dacVar = dacVarArr[i];
                }
            }
            if (dacVar != null && dacVar.a) {
                return dacVar;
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
        z58 z58Var;
        boolean z;
        boolean z2;
        int i3;
        dac b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        eac eacVar = this.b;
        if (i4 != 0) {
            z58Var = eacVar.n;
        } else {
            byte[] bArr = b.e;
            String str = wkc.a;
            int length = bArr.length;
            z58 z58Var2 = this.k;
            z58Var2.L(length, bArr);
            i4 = bArr.length;
            z58Var = z58Var2;
        }
        int i5 = this.f;
        if (eacVar.k && eacVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        z58 z58Var3 = this.j;
        byte[] bArr2 = z58Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        z58Var3.N(0);
        jac jacVar = this.a;
        jacVar.b(z58Var3, 1, 1);
        jacVar.b(z58Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        z58 z58Var4 = this.c;
        if (!z) {
            z58Var4.K(8);
            byte[] bArr3 = z58Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            jacVar.b(z58Var4, 8, 1);
            return i4 + 9;
        }
        z58 z58Var5 = eacVar.n;
        int H = z58Var5.H();
        z58Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            z58Var4.K(i6);
            byte[] bArr4 = z58Var4.a;
            z58Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            z58Var4 = z58Var5;
        }
        jacVar.b(z58Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        eac eacVar = this.b;
        eacVar.d = 0;
        eacVar.p = 0L;
        eacVar.q = false;
        eacVar.k = false;
        eacVar.o = false;
        eacVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
