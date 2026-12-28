package defpackage;
public final class gw4 {
    public final axe a;
    public bxe d;
    public if3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public dt4 l;
    public dt4 m;
    public boolean n;
    public final vwe b = new vwe();
    public final z68 c = new z68();
    public final z68 j = new z68(1);
    public final z68 k = new z68();

    public gw4(axe axeVar, bxe bxeVar, if3 if3Var, dt4 dt4Var) {
        this.a = axeVar;
        this.d = bxeVar;
        this.e = if3Var;
        this.m = dt4Var;
        if (bbg.e(dt4Var.t)) {
            this.l = dt4Var;
        }
        this.d = bxeVar;
        this.e = if3Var;
        if (this.l == null) {
            axeVar.g(this.m);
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

    public final uwe b() {
        if (this.n) {
            vwe vweVar = this.b;
            if3 if3Var = vweVar.a;
            String str = t7f.a;
            int i = if3Var.a;
            uwe uweVar = vweVar.m;
            if (uweVar == null) {
                uwe[] uweVarArr = this.d.a.n;
                if (uweVarArr == null) {
                    uweVar = null;
                } else {
                    uweVar = uweVarArr[i];
                }
            }
            if (uweVar != null && uweVar.a) {
                return uweVar;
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
        z68 z68Var;
        boolean z;
        boolean z2;
        int i3;
        uwe b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        vwe vweVar = this.b;
        if (i4 != 0) {
            z68Var = vweVar.n;
        } else {
            byte[] bArr = b.e;
            String str = t7f.a;
            int length = bArr.length;
            z68 z68Var2 = this.k;
            z68Var2.L(length, bArr);
            i4 = bArr.length;
            z68Var = z68Var2;
        }
        int i5 = this.f;
        if (vweVar.k && vweVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        z68 z68Var3 = this.j;
        byte[] bArr2 = z68Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        z68Var3.N(0);
        axe axeVar = this.a;
        axeVar.b(z68Var3, 1, 1);
        axeVar.b(z68Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        z68 z68Var4 = this.c;
        if (!z) {
            z68Var4.K(8);
            byte[] bArr3 = z68Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            axeVar.b(z68Var4, 8, 1);
            return i4 + 9;
        }
        z68 z68Var5 = vweVar.n;
        int H = z68Var5.H();
        z68Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            z68Var4.K(i6);
            byte[] bArr4 = z68Var4.a;
            z68Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            z68Var4 = z68Var5;
        }
        axeVar.b(z68Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        vwe vweVar = this.b;
        vweVar.d = 0;
        vweVar.p = 0L;
        vweVar.q = false;
        vweVar.k = false;
        vweVar.o = false;
        vweVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
