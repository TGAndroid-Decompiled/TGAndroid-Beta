package defpackage;
public final class dab {
    public static final dab f = new dab(f4c.b, 0, 0, 0);
    public final int a;
    public final f4c b;
    public final int c;
    public final int d;
    public final byte e;

    public dab(f4c f4cVar, int i, int i2, int i3) {
        byte b;
        this.b = f4cVar;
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

    public final dab a(int i) {
        int i2;
        f4c f4cVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = km5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            f4cVar.getClass();
            i4 += i7;
            f4cVar = new wva(f4cVar, i6, i7);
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
        dab dabVar = new dab(f4cVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return dabVar.b(i + 1);
        }
        return dabVar;
    }

    public final dab b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        f4c f4cVar = this.b;
        f4cVar.getClass();
        return new dab(new zj0(f4cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(dab dabVar) {
        int i = this.d + (km5.b[this.a][dabVar.a] >> 16);
        int i2 = dabVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += dabVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= dabVar.d) {
            return true;
        }
        return false;
    }

    public final dab d(int i, int i2) {
        int i3;
        int i4 = this.d;
        f4c f4cVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = km5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            f4cVar.getClass();
            i4 += i8;
            f4cVar = new wva(f4cVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        f4cVar.getClass();
        return new dab(new wva(f4cVar, i2, i3), i, 0, i4 + i3);
    }

    public final dab e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = km5.d[i4][i];
        f4c f4cVar = this.b;
        f4cVar.getClass();
        return new dab(new wva(new wva(f4cVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", km5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
