package defpackage;
public final class g5b {
    public static final g5b f = new g5b(dzb.b, 0, 0, 0);
    public final int a;
    public final dzb b;
    public final int c;
    public final int d;
    public final byte e;

    public g5b(dzb dzbVar, int i, int i2, int i3) {
        byte b;
        this.b = dzbVar;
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

    public final g5b a(int i) {
        int i2;
        dzb dzbVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = aj5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            dzbVar.getClass();
            i4 += i7;
            dzbVar = new fra(dzbVar, i6, i7);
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
        g5b g5bVar = new g5b(dzbVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return g5bVar.b(i + 1);
        }
        return g5bVar;
    }

    public final g5b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        dzb dzbVar = this.b;
        dzbVar.getClass();
        return new g5b(new aj0(dzbVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(g5b g5bVar) {
        int i = this.d + (aj5.b[this.a][g5bVar.a] >> 16);
        int i2 = g5bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += g5bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= g5bVar.d) {
            return true;
        }
        return false;
    }

    public final g5b d(int i, int i2) {
        int i3;
        int i4 = this.d;
        dzb dzbVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = aj5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            dzbVar.getClass();
            i4 += i8;
            dzbVar = new fra(dzbVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        dzbVar.getClass();
        return new g5b(new fra(dzbVar, i2, i3), i, 0, i4 + i3);
    }

    public final g5b e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = aj5.d[i4][i];
        dzb dzbVar = this.b;
        dzbVar.getClass();
        return new g5b(new fra(new fra(dzbVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", aj5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
