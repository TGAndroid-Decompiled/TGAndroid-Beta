package defpackage;
public final class cv4 {
    public final wbc a;
    public xbc d;
    public lf3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public fs4 l;
    public fs4 m;
    public boolean n;
    public final rbc b = new rbc();
    public final p68 c = new p68();
    public final p68 j = new p68(1);
    public final p68 k = new p68();

    public cv4(wbc wbcVar, xbc xbcVar, lf3 lf3Var, fs4 fs4Var) {
        this.a = wbcVar;
        this.d = xbcVar;
        this.e = lf3Var;
        this.m = fs4Var;
        if (ied.e(fs4Var.t)) {
            this.l = fs4Var;
        }
        this.d = xbcVar;
        this.e = lf3Var;
        if (this.l == null) {
            wbcVar.g(this.m);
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

    public final qbc b() {
        if (this.n) {
            rbc rbcVar = this.b;
            lf3 lf3Var = rbcVar.a;
            String str = gmc.a;
            int i = lf3Var.a;
            qbc qbcVar = rbcVar.m;
            if (qbcVar == null) {
                qbc[] qbcVarArr = this.d.a.n;
                if (qbcVarArr == null) {
                    qbcVar = null;
                } else {
                    qbcVar = qbcVarArr[i];
                }
            }
            if (qbcVar != null && qbcVar.a) {
                return qbcVar;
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
        p68 p68Var;
        boolean z;
        boolean z2;
        int i3;
        qbc b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        rbc rbcVar = this.b;
        if (i4 != 0) {
            p68Var = rbcVar.n;
        } else {
            byte[] bArr = b.e;
            String str = gmc.a;
            int length = bArr.length;
            p68 p68Var2 = this.k;
            p68Var2.L(length, bArr);
            i4 = bArr.length;
            p68Var = p68Var2;
        }
        int i5 = this.f;
        if (rbcVar.k && rbcVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        p68 p68Var3 = this.j;
        byte[] bArr2 = p68Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        p68Var3.N(0);
        wbc wbcVar = this.a;
        wbcVar.b(p68Var3, 1, 1);
        wbcVar.b(p68Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        p68 p68Var4 = this.c;
        if (!z) {
            p68Var4.K(8);
            byte[] bArr3 = p68Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            wbcVar.b(p68Var4, 8, 1);
            return i4 + 9;
        }
        p68 p68Var5 = rbcVar.n;
        int H = p68Var5.H();
        p68Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            p68Var4.K(i6);
            byte[] bArr4 = p68Var4.a;
            p68Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            p68Var4 = p68Var5;
        }
        wbcVar.b(p68Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        rbc rbcVar = this.b;
        rbcVar.d = 0;
        rbcVar.p = 0L;
        rbcVar.q = false;
        rbcVar.k = false;
        rbcVar.o = false;
        rbcVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
