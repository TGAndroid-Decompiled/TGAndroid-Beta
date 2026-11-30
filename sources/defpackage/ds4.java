package defpackage;
public final class ds4 {
    public final o4c a;
    public p4c d;
    public yc3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public ip4 l;
    public ip4 m;
    public boolean n;
    public final j4c b = new j4c();
    public final b08 c = new b08();
    public final b08 j = new b08(1);
    public final b08 k = new b08();

    public ds4(o4c o4cVar, p4c p4cVar, yc3 yc3Var, ip4 ip4Var) {
        this.a = o4cVar;
        this.d = p4cVar;
        this.e = yc3Var;
        this.m = ip4Var;
        if (p6d.e(ip4Var.t)) {
            this.l = ip4Var;
        }
        this.d = p4cVar;
        this.e = yc3Var;
        if (this.l == null) {
            o4cVar.g(this.m);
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

    public final i4c b() {
        if (this.n) {
            j4c j4cVar = this.b;
            yc3 yc3Var = j4cVar.a;
            String str = xec.a;
            int i = yc3Var.a;
            i4c i4cVar = j4cVar.m;
            if (i4cVar == null) {
                i4c[] i4cVarArr = this.d.a.n;
                if (i4cVarArr == null) {
                    i4cVar = null;
                } else {
                    i4cVar = i4cVarArr[i];
                }
            }
            if (i4cVar != null && i4cVar.a) {
                return i4cVar;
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
        b08 b08Var;
        boolean z;
        boolean z2;
        int i3;
        i4c b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        j4c j4cVar = this.b;
        if (i4 != 0) {
            b08Var = j4cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = xec.a;
            int length = bArr.length;
            b08 b08Var2 = this.k;
            b08Var2.L(length, bArr);
            i4 = bArr.length;
            b08Var = b08Var2;
        }
        int i5 = this.f;
        if (j4cVar.k && j4cVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        b08 b08Var3 = this.j;
        byte[] bArr2 = b08Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        b08Var3.N(0);
        o4c o4cVar = this.a;
        o4cVar.b(b08Var3, 1, 1);
        o4cVar.b(b08Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        b08 b08Var4 = this.c;
        if (!z) {
            b08Var4.K(8);
            byte[] bArr3 = b08Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            o4cVar.b(b08Var4, 8, 1);
            return i4 + 9;
        }
        b08 b08Var5 = j4cVar.n;
        int H = b08Var5.H();
        b08Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            b08Var4.K(i6);
            byte[] bArr4 = b08Var4.a;
            b08Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            b08Var4 = b08Var5;
        }
        o4cVar.b(b08Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        j4c j4cVar = this.b;
        j4cVar.d = 0;
        j4cVar.p = 0L;
        j4cVar.q = false;
        j4cVar.k = false;
        j4cVar.o = false;
        j4cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
