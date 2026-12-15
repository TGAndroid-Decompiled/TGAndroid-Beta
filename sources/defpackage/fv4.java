package defpackage;
public final class fv4 {
    public final fcc a;
    public gcc d;
    public lf3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public is4 l;
    public is4 m;
    public boolean n;
    public final acc b = new acc();
    public final t68 c = new t68();
    public final t68 j = new t68(1);
    public final t68 k = new t68();

    public fv4(fcc fccVar, gcc gccVar, lf3 lf3Var, is4 is4Var) {
        this.a = fccVar;
        this.d = gccVar;
        this.e = lf3Var;
        this.m = is4Var;
        if (ted.e(is4Var.t)) {
            this.l = is4Var;
        }
        this.d = gccVar;
        this.e = lf3Var;
        if (this.l == null) {
            fccVar.g(this.m);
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

    public final zbc b() {
        if (this.n) {
            acc accVar = this.b;
            lf3 lf3Var = accVar.a;
            String str = pmc.a;
            int i = lf3Var.a;
            zbc zbcVar = accVar.m;
            if (zbcVar == null) {
                zbc[] zbcVarArr = this.d.a.n;
                if (zbcVarArr == null) {
                    zbcVar = null;
                } else {
                    zbcVar = zbcVarArr[i];
                }
            }
            if (zbcVar != null && zbcVar.a) {
                return zbcVar;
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
        t68 t68Var;
        boolean z;
        boolean z2;
        int i3;
        zbc b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        acc accVar = this.b;
        if (i4 != 0) {
            t68Var = accVar.n;
        } else {
            byte[] bArr = b.e;
            String str = pmc.a;
            int length = bArr.length;
            t68 t68Var2 = this.k;
            t68Var2.L(length, bArr);
            i4 = bArr.length;
            t68Var = t68Var2;
        }
        int i5 = this.f;
        if (accVar.k && accVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        t68 t68Var3 = this.j;
        byte[] bArr2 = t68Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        t68Var3.N(0);
        fcc fccVar = this.a;
        fccVar.b(t68Var3, 1, 1);
        fccVar.b(t68Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        t68 t68Var4 = this.c;
        if (!z) {
            t68Var4.K(8);
            byte[] bArr3 = t68Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            fccVar.b(t68Var4, 8, 1);
            return i4 + 9;
        }
        t68 t68Var5 = accVar.n;
        int H = t68Var5.H();
        t68Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            t68Var4.K(i6);
            byte[] bArr4 = t68Var4.a;
            t68Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            t68Var4 = t68Var5;
        }
        fccVar.b(t68Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        acc accVar = this.b;
        accVar.d = 0;
        accVar.p = 0L;
        accVar.q = false;
        accVar.k = false;
        accVar.o = false;
        accVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
