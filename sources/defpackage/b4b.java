package defpackage;
public final class b4b {
    public static final b4b f = new b4b(vxb.b, 0, 0, 0);
    public final int a;
    public final vxb b;
    public final int c;
    public final int d;
    public final byte e;

    public b4b(vxb vxbVar, int i, int i2, int i3) {
        byte b;
        this.b = vxbVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        if (i2 > 62) {
            b = 21;
        } else if (i2 > 31) {
            b = 20;
        } else if (i2 > 0) {
            b = 10;
        } else {
            b = 0;
        }
        this.e = b;
    }

    public final b4b a(int i) {
        int i2;
        vxb vxbVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = di5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            vxbVar.getClass();
            i4 += i7;
            vxbVar = new ypa(vxbVar, i6, i7);
        }
        int i8 = this.c;
        if (i8 != 0 && i8 != 31) {
            if (i8 == 62) {
                i2 = 9;
            } else {
                i2 = 8;
            }
        } else {
            i2 = 18;
        }
        int i9 = i8 + 1;
        b4b b4bVar = new b4b(vxbVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return b4bVar.b(i + 1);
        }
        return b4bVar;
    }

    public final b4b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        vxb vxbVar = this.b;
        vxbVar.getClass();
        return new b4b(new pi0(vxbVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(b4b b4bVar) {
        int i = this.d + (di5.b[this.a][b4bVar.a] >> 16);
        int i2 = b4bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += b4bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= b4bVar.d) {
            return true;
        }
        return false;
    }

    public final b4b d(int i, int i2) {
        int i3;
        int i4 = this.d;
        vxb vxbVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = di5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            vxbVar.getClass();
            i4 += i8;
            vxbVar = new ypa(vxbVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        vxbVar.getClass();
        return new b4b(new ypa(vxbVar, i2, i3), i, 0, i4 + i3);
    }

    public final b4b e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = di5.d[i4][i];
        vxb vxbVar = this.b;
        vxbVar.getClass();
        return new b4b(new ypa(new ypa(vxbVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", di5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
