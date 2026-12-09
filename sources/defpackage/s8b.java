package defpackage;
public final class s8b {
    public static final s8b f = new s8b(m2c.b, 0, 0, 0);
    public final int a;
    public final m2c b;
    public final int c;
    public final int d;
    public final byte e;

    public s8b(m2c m2cVar, int i, int i2, int i3) {
        byte b;
        this.b = m2cVar;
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

    public final s8b a(int i) {
        int i2;
        m2c m2cVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = ol5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            m2cVar.getClass();
            i4 += i7;
            m2cVar = new rua(m2cVar, i6, i7);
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
        s8b s8bVar = new s8b(m2cVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return s8bVar.b(i + 1);
        }
        return s8bVar;
    }

    public final s8b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        m2c m2cVar = this.b;
        m2cVar.getClass();
        return new s8b(new yj0(m2cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(s8b s8bVar) {
        int i = this.d + (ol5.b[this.a][s8bVar.a] >> 16);
        int i2 = s8bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += s8bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= s8bVar.d) {
            return true;
        }
        return false;
    }

    public final s8b d(int i, int i2) {
        int i3;
        int i4 = this.d;
        m2c m2cVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = ol5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            m2cVar.getClass();
            i4 += i8;
            m2cVar = new rua(m2cVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        m2cVar.getClass();
        return new s8b(new rua(m2cVar, i2, i3), i, 0, i4 + i3);
    }

    public final s8b e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = ol5.d[i4][i];
        m2c m2cVar = this.b;
        m2cVar.getClass();
        return new s8b(new rua(new rua(m2cVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", ol5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
