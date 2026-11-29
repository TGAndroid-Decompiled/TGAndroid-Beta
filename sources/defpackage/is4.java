package defpackage;
public final class is4 {
    public final y4c a;
    public z4c d;
    public xd3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public np4 l;
    public np4 m;
    public boolean n;
    public final t4c b = new t4c();
    public final n08 c = new n08();
    public final n08 j = new n08(1);
    public final n08 k = new n08();

    public is4(y4c y4cVar, z4c z4cVar, xd3 xd3Var, np4 np4Var) {
        this.a = y4cVar;
        this.d = z4cVar;
        this.e = xd3Var;
        this.m = np4Var;
        if (b7d.e(np4Var.t)) {
            this.l = np4Var;
        }
        this.d = z4cVar;
        this.e = xd3Var;
        if (this.l == null) {
            y4cVar.g(this.m);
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

    public final s4c b() {
        if (this.n) {
            t4c t4cVar = this.b;
            xd3 xd3Var = t4cVar.a;
            String str = ifc.a;
            int i = xd3Var.a;
            s4c s4cVar = t4cVar.m;
            if (s4cVar == null) {
                s4c[] s4cVarArr = this.d.a.n;
                if (s4cVarArr == null) {
                    s4cVar = null;
                } else {
                    s4cVar = s4cVarArr[i];
                }
            }
            if (s4cVar != null && s4cVar.a) {
                return s4cVar;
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
        n08 n08Var;
        boolean z;
        boolean z2;
        int i3;
        s4c b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        t4c t4cVar = this.b;
        if (i4 != 0) {
            n08Var = t4cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = ifc.a;
            int length = bArr.length;
            n08 n08Var2 = this.k;
            n08Var2.L(length, bArr);
            i4 = bArr.length;
            n08Var = n08Var2;
        }
        int i5 = this.f;
        if (t4cVar.k && t4cVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        n08 n08Var3 = this.j;
        byte[] bArr2 = n08Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        n08Var3.N(0);
        y4c y4cVar = this.a;
        y4cVar.b(n08Var3, 1, 1);
        y4cVar.b(n08Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        n08 n08Var4 = this.c;
        if (!z) {
            n08Var4.K(8);
            byte[] bArr3 = n08Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            y4cVar.b(n08Var4, 8, 1);
            return i4 + 9;
        }
        n08 n08Var5 = t4cVar.n;
        int H = n08Var5.H();
        n08Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            n08Var4.K(i6);
            byte[] bArr4 = n08Var4.a;
            n08Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            n08Var4 = n08Var5;
        }
        y4cVar.b(n08Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        t4c t4cVar = this.b;
        t4cVar.d = 0;
        t4cVar.p = 0L;
        t4cVar.q = false;
        t4cVar.k = false;
        t4cVar.o = false;
        t4cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
