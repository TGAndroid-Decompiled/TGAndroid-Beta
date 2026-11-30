package defpackage;
public final class v2b {
    public static final v2b f = new v2b(owb.b, 0, 0, 0);
    public final int a;
    public final owb b;
    public final int c;
    public final int d;
    public final byte e;

    public v2b(owb owbVar, int i, int i2, int i3) {
        byte b;
        this.b = owbVar;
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

    public final v2b a(int i) {
        int i2;
        owb owbVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = zg5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            owbVar.getClass();
            i4 += i7;
            owbVar = new roa(owbVar, i6, i7);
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
        v2b v2bVar = new v2b(owbVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return v2bVar.b(i + 1);
        }
        return v2bVar;
    }

    public final v2b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        owb owbVar = this.b;
        owbVar.getClass();
        return new v2b(new pi0(owbVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(v2b v2bVar) {
        int i = this.d + (zg5.b[this.a][v2bVar.a] >> 16);
        int i2 = v2bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += v2bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= v2bVar.d) {
            return true;
        }
        return false;
    }

    public final v2b d(int i, int i2) {
        int i3;
        int i4 = this.d;
        owb owbVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = zg5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            owbVar.getClass();
            i4 += i8;
            owbVar = new roa(owbVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        owbVar.getClass();
        return new v2b(new roa(owbVar, i2, i3), i, 0, i4 + i3);
    }

    public final v2b e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = zg5.d[i4][i];
        owb owbVar = this.b;
        owbVar.getClass();
        return new v2b(new roa(new roa(owbVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", zg5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
