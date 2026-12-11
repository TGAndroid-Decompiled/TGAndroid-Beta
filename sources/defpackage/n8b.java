package defpackage;
public final class n8b {
    public static final n8b f = new n8b(g2c.b, 0, 0, 0);
    public final int a;
    public final g2c b;
    public final int c;
    public final int d;
    public final byte e;

    public n8b(g2c g2cVar, int i, int i2, int i3) {
        byte b;
        this.b = g2cVar;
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

    public final n8b a(int i) {
        int i2;
        g2c g2cVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = nl5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            g2cVar.getClass();
            i4 += i7;
            g2cVar = new lua(g2cVar, i6, i7);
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
        n8b n8bVar = new n8b(g2cVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return n8bVar.b(i + 1);
        }
        return n8bVar;
    }

    public final n8b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        g2c g2cVar = this.b;
        g2cVar.getClass();
        return new n8b(new zj0(g2cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(n8b n8bVar) {
        int i = this.d + (nl5.b[this.a][n8bVar.a] >> 16);
        int i2 = n8bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += n8bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= n8bVar.d) {
            return true;
        }
        return false;
    }

    public final n8b d(int i, int i2) {
        int i3;
        int i4 = this.d;
        g2c g2cVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = nl5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            g2cVar.getClass();
            i4 += i8;
            g2cVar = new lua(g2cVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        g2cVar.getClass();
        return new n8b(new lua(g2cVar, i2, i3), i, 0, i4 + i3);
    }

    public final n8b e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = nl5.d[i4][i];
        g2c g2cVar = this.b;
        g2cVar.getClass();
        return new n8b(new lua(new lua(g2cVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", nl5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
