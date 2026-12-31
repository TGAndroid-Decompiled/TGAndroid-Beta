package defpackage;
public final class h3b {
    public static final h3b f = new h3b(y0f.b, 0, 0, 0);
    public final int a;
    public final y0f b;
    public final int c;
    public final int d;
    public final byte e;

    public h3b(y0f y0fVar, int i, int i2, int i3) {
        byte b;
        this.b = y0fVar;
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

    public final h3b a(int i) {
        int i2;
        y0f y0fVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = mj5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            y0fVar.getClass();
            i4 += i7;
            y0fVar = new lpa(y0fVar, i6, i7);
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
        h3b h3bVar = new h3b(y0fVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return h3bVar.b(i + 1);
        }
        return h3bVar;
    }

    public final h3b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        y0f y0fVar = this.b;
        y0fVar.getClass();
        return new h3b(new hk0(y0fVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(h3b h3bVar) {
        int i = this.d + (mj5.b[this.a][h3bVar.a] >> 16);
        int i2 = h3bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += h3bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= h3bVar.d) {
            return true;
        }
        return false;
    }

    public final h3b d(int i, int i2) {
        int i3;
        int i4 = this.d;
        y0f y0fVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = mj5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            y0fVar.getClass();
            i4 += i8;
            y0fVar = new lpa(y0fVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        y0fVar.getClass();
        return new h3b(new lpa(y0fVar, i2, i3), i, 0, i4 + i3);
    }

    public final h3b e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = mj5.d[i4][i];
        y0f y0fVar = this.b;
        y0fVar.getClass();
        return new h3b(new lpa(new lpa(y0fVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", mj5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
