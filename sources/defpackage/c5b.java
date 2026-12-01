package defpackage;
public final class c5b {
    public static final c5b f = new c5b(yyb.b, 0, 0, 0);
    public final int a;
    public final yyb b;
    public final int c;
    public final int d;
    public final byte e;

    public c5b(yyb yybVar, int i, int i2, int i3) {
        byte b;
        this.b = yybVar;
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

    public final c5b a(int i) {
        int i2;
        yyb yybVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = aj5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            yybVar.getClass();
            i4 += i7;
            yybVar = new bra(yybVar, i6, i7);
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
        c5b c5bVar = new c5b(yybVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return c5bVar.b(i + 1);
        }
        return c5bVar;
    }

    public final c5b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        yyb yybVar = this.b;
        yybVar.getClass();
        return new c5b(new aj0(yybVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(c5b c5bVar) {
        int i = this.d + (aj5.b[this.a][c5bVar.a] >> 16);
        int i2 = c5bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += c5bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= c5bVar.d) {
            return true;
        }
        return false;
    }

    public final c5b d(int i, int i2) {
        int i3;
        int i4 = this.d;
        yyb yybVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = aj5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            yybVar.getClass();
            i4 += i8;
            yybVar = new bra(yybVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        yybVar.getClass();
        return new c5b(new bra(yybVar, i2, i3), i, 0, i4 + i3);
    }

    public final c5b e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = aj5.d[i4][i];
        yyb yybVar = this.b;
        yybVar.getClass();
        return new c5b(new bra(new bra(yybVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", aj5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
