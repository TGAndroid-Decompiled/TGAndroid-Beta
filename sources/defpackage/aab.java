package defpackage;
public final class aab {
    public static final aab f = new aab(y3c.b, 0, 0, 0);
    public final int a;
    public final y3c b;
    public final int c;
    public final int d;
    public final byte e;

    public aab(y3c y3cVar, int i, int i2, int i3) {
        byte b;
        this.b = y3cVar;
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

    public final aab a(int i) {
        int i2;
        y3c y3cVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = im5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            y3cVar.getClass();
            i4 += i7;
            y3cVar = new tva(y3cVar, i6, i7);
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
        aab aabVar = new aab(y3cVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return aabVar.b(i + 1);
        }
        return aabVar;
    }

    public final aab b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        y3c y3cVar = this.b;
        y3cVar.getClass();
        return new aab(new zj0(y3cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(aab aabVar) {
        int i = this.d + (im5.b[this.a][aabVar.a] >> 16);
        int i2 = aabVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += aabVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= aabVar.d) {
            return true;
        }
        return false;
    }

    public final aab d(int i, int i2) {
        int i3;
        int i4 = this.d;
        y3c y3cVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = im5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            y3cVar.getClass();
            i4 += i8;
            y3cVar = new tva(y3cVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        y3cVar.getClass();
        return new aab(new tva(y3cVar, i2, i3), i, 0, i4 + i3);
    }

    public final aab e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = im5.d[i4][i];
        y3c y3cVar = this.b;
        y3cVar.getClass();
        return new aab(new tva(new tva(y3cVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", im5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
