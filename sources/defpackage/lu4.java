package defpackage;
public final class lu4 {
    public final p9c a;
    public q9c d;
    public ue3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public or4 l;
    public or4 m;
    public boolean n;
    public final k9c b = new k9c();
    public final r48 c = new r48();
    public final r48 j = new r48(1);
    public final r48 k = new r48();

    public lu4(p9c p9cVar, q9c q9cVar, ue3 ue3Var, or4 or4Var) {
        this.a = p9cVar;
        this.d = q9cVar;
        this.e = ue3Var;
        this.m = or4Var;
        if (ecd.e(or4Var.t)) {
            this.l = or4Var;
        }
        this.d = q9cVar;
        this.e = ue3Var;
        if (this.l == null) {
            p9cVar.g(this.m);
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

    public final j9c b() {
        if (this.n) {
            k9c k9cVar = this.b;
            ue3 ue3Var = k9cVar.a;
            String str = dkc.a;
            int i = ue3Var.a;
            j9c j9cVar = k9cVar.m;
            if (j9cVar == null) {
                j9c[] j9cVarArr = this.d.a.n;
                if (j9cVarArr == null) {
                    j9cVar = null;
                } else {
                    j9cVar = j9cVarArr[i];
                }
            }
            if (j9cVar != null && j9cVar.a) {
                return j9cVar;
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
        r48 r48Var;
        boolean z;
        boolean z2;
        int i3;
        j9c b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        k9c k9cVar = this.b;
        if (i4 != 0) {
            r48Var = k9cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = dkc.a;
            int length = bArr.length;
            r48 r48Var2 = this.k;
            r48Var2.L(length, bArr);
            i4 = bArr.length;
            r48Var = r48Var2;
        }
        int i5 = this.f;
        if (k9cVar.k && k9cVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        r48 r48Var3 = this.j;
        byte[] bArr2 = r48Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        r48Var3.N(0);
        p9c p9cVar = this.a;
        p9cVar.b(r48Var3, 1, 1);
        p9cVar.b(r48Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        r48 r48Var4 = this.c;
        if (!z) {
            r48Var4.K(8);
            byte[] bArr3 = r48Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            p9cVar.b(r48Var4, 8, 1);
            return i4 + 9;
        }
        r48 r48Var5 = k9cVar.n;
        int H = r48Var5.H();
        r48Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            r48Var4.K(i6);
            byte[] bArr4 = r48Var4.a;
            r48Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            r48Var4 = r48Var5;
        }
        p9cVar.b(r48Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        k9c k9cVar = this.b;
        k9cVar.d = 0;
        k9cVar.p = 0L;
        k9cVar.q = false;
        k9cVar.k = false;
        k9cVar.o = false;
        k9cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
