package defpackage;
public final class b3b {
    public static final b3b f = new b3b(ywb.b, 0, 0, 0);
    public final int a;
    public final ywb b;
    public final int c;
    public final int d;
    public final byte e;

    public b3b(ywb ywbVar, int i, int i2, int i3) {
        byte b;
        this.b = ywbVar;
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

    public final b3b a(int i) {
        int i2;
        ywb ywbVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = uh5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            ywbVar.getClass();
            i4 += i7;
            ywbVar = new zoa(ywbVar, i6, i7);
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
        b3b b3bVar = new b3b(ywbVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return b3bVar.b(i + 1);
        }
        return b3bVar;
    }

    public final b3b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        ywb ywbVar = this.b;
        ywbVar.getClass();
        return new b3b(new pj0(ywbVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(b3b b3bVar) {
        int i = this.d + (uh5.b[this.a][b3bVar.a] >> 16);
        int i2 = b3bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += b3bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= b3bVar.d) {
            return true;
        }
        return false;
    }

    public final b3b d(int i, int i2) {
        int i3;
        int i4 = this.d;
        ywb ywbVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = uh5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            ywbVar.getClass();
            i4 += i8;
            ywbVar = new zoa(ywbVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        ywbVar.getClass();
        return new b3b(new zoa(ywbVar, i2, i3), i, 0, i4 + i3);
    }

    public final b3b e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = uh5.d[i4][i];
        ywb ywbVar = this.b;
        ywbVar.getClass();
        return new b3b(new zoa(new zoa(ywbVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", uh5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
