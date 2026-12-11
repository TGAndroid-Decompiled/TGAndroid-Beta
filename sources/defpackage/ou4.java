package defpackage;
public final class ou4 {
    public final dac a;
    public eac d;
    public xe3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public sr4 l;
    public sr4 m;
    public boolean n;
    public final y9c b = new y9c();
    public final o58 c = new o58();
    public final o58 j = new o58(1);
    public final o58 k = new o58();

    public ou4(dac dacVar, eac eacVar, xe3 xe3Var, sr4 sr4Var) {
        this.a = dacVar;
        this.d = eacVar;
        this.e = xe3Var;
        this.m = sr4Var;
        if (pcd.e(sr4Var.t)) {
            this.l = sr4Var;
        }
        this.d = eacVar;
        this.e = xe3Var;
        if (this.l == null) {
            dacVar.g(this.m);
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

    public final x9c b() {
        if (this.n) {
            y9c y9cVar = this.b;
            xe3 xe3Var = y9cVar.a;
            String str = nkc.a;
            int i = xe3Var.a;
            x9c x9cVar = y9cVar.m;
            if (x9cVar == null) {
                x9c[] x9cVarArr = this.d.a.n;
                if (x9cVarArr == null) {
                    x9cVar = null;
                } else {
                    x9cVar = x9cVarArr[i];
                }
            }
            if (x9cVar != null && x9cVar.a) {
                return x9cVar;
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
        o58 o58Var;
        boolean z;
        boolean z2;
        int i3;
        x9c b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        y9c y9cVar = this.b;
        if (i4 != 0) {
            o58Var = y9cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = nkc.a;
            int length = bArr.length;
            o58 o58Var2 = this.k;
            o58Var2.L(length, bArr);
            i4 = bArr.length;
            o58Var = o58Var2;
        }
        int i5 = this.f;
        if (y9cVar.k && y9cVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        o58 o58Var3 = this.j;
        byte[] bArr2 = o58Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        o58Var3.N(0);
        dac dacVar = this.a;
        dacVar.b(o58Var3, 1, 1);
        dacVar.b(o58Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        o58 o58Var4 = this.c;
        if (!z) {
            o58Var4.K(8);
            byte[] bArr3 = o58Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            dacVar.b(o58Var4, 8, 1);
            return i4 + 9;
        }
        o58 o58Var5 = y9cVar.n;
        int H = o58Var5.H();
        o58Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            o58Var4.K(i6);
            byte[] bArr4 = o58Var4.a;
            o58Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            o58Var4 = o58Var5;
        }
        dacVar.b(o58Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        y9c y9cVar = this.b;
        y9cVar.d = 0;
        y9cVar.p = 0L;
        y9cVar.q = false;
        y9cVar.k = false;
        y9cVar.o = false;
        y9cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
