package defpackage;
public final class hu4 {
    public final j9c a;
    public k9c d;
    public oe3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public mr4 l;
    public mr4 m;
    public boolean n;
    public final e9c b = new e9c();
    public final l48 c = new l48();
    public final l48 j = new l48(1);
    public final l48 k = new l48();

    public hu4(j9c j9cVar, k9c k9cVar, oe3 oe3Var, mr4 mr4Var) {
        this.a = j9cVar;
        this.d = k9cVar;
        this.e = oe3Var;
        this.m = mr4Var;
        if (ybd.e(mr4Var.t)) {
            this.l = mr4Var;
        }
        this.d = k9cVar;
        this.e = oe3Var;
        if (this.l == null) {
            j9cVar.g(this.m);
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

    public final d9c b() {
        if (this.n) {
            e9c e9cVar = this.b;
            oe3 oe3Var = e9cVar.a;
            String str = wjc.a;
            int i = oe3Var.a;
            d9c d9cVar = e9cVar.m;
            if (d9cVar == null) {
                d9c[] d9cVarArr = this.d.a.n;
                if (d9cVarArr == null) {
                    d9cVar = null;
                } else {
                    d9cVar = d9cVarArr[i];
                }
            }
            if (d9cVar != null && d9cVar.a) {
                return d9cVar;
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
        l48 l48Var;
        boolean z;
        boolean z2;
        int i3;
        d9c b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        e9c e9cVar = this.b;
        if (i4 != 0) {
            l48Var = e9cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = wjc.a;
            int length = bArr.length;
            l48 l48Var2 = this.k;
            l48Var2.L(length, bArr);
            i4 = bArr.length;
            l48Var = l48Var2;
        }
        int i5 = this.f;
        if (e9cVar.k && e9cVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        l48 l48Var3 = this.j;
        byte[] bArr2 = l48Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        l48Var3.N(0);
        j9c j9cVar = this.a;
        j9cVar.b(l48Var3, 1, 1);
        j9cVar.b(l48Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        l48 l48Var4 = this.c;
        if (!z) {
            l48Var4.K(8);
            byte[] bArr3 = l48Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            j9cVar.b(l48Var4, 8, 1);
            return i4 + 9;
        }
        l48 l48Var5 = e9cVar.n;
        int H = l48Var5.H();
        l48Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            l48Var4.K(i6);
            byte[] bArr4 = l48Var4.a;
            l48Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            l48Var4 = l48Var5;
        }
        j9cVar.b(l48Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        e9c e9cVar = this.b;
        e9cVar.d = 0;
        e9cVar.p = 0L;
        e9cVar.q = false;
        e9cVar.k = false;
        e9cVar.o = false;
        e9cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
