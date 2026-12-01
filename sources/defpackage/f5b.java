package defpackage;
public final class f5b {
    public static final f5b f = new f5b(bzb.b, 0, 0, 0);
    public final int a;
    public final bzb b;
    public final int c;
    public final int d;
    public final byte e;

    public f5b(bzb bzbVar, int i, int i2, int i3) {
        byte b;
        this.b = bzbVar;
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

    public final f5b a(int i) {
        int i2;
        bzb bzbVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = bj5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            bzbVar.getClass();
            i4 += i7;
            bzbVar = new era(bzbVar, i6, i7);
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
        f5b f5bVar = new f5b(bzbVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return f5bVar.b(i + 1);
        }
        return f5bVar;
    }

    public final f5b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        bzb bzbVar = this.b;
        bzbVar.getClass();
        return new f5b(new aj0(bzbVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(f5b f5bVar) {
        int i = this.d + (bj5.b[this.a][f5bVar.a] >> 16);
        int i2 = f5bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += f5bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= f5bVar.d) {
            return true;
        }
        return false;
    }

    public final f5b d(int i, int i2) {
        int i3;
        int i4 = this.d;
        bzb bzbVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = bj5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            bzbVar.getClass();
            i4 += i8;
            bzbVar = new era(bzbVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        bzbVar.getClass();
        return new f5b(new era(bzbVar, i2, i3), i, 0, i4 + i3);
    }

    public final f5b e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = bj5.d[i4][i];
        bzb bzbVar = this.b;
        bzbVar.getClass();
        return new f5b(new era(new era(bzbVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", bj5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
