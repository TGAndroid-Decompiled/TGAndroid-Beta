package defpackage;
public final class eab {
    public static final eab f = new eab(h4c.b, 0, 0, 0);
    public final int a;
    public final h4c b;
    public final int c;
    public final int d;
    public final byte e;

    public eab(h4c h4cVar, int i, int i2, int i3) {
        byte b;
        this.b = h4cVar;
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

    public final eab a(int i) {
        int i2;
        h4c h4cVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = lm5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            h4cVar.getClass();
            i4 += i7;
            h4cVar = new xva(h4cVar, i6, i7);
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
        eab eabVar = new eab(h4cVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return eabVar.b(i + 1);
        }
        return eabVar;
    }

    public final eab b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        h4c h4cVar = this.b;
        h4cVar.getClass();
        return new eab(new zj0(h4cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(eab eabVar) {
        int i = this.d + (lm5.b[this.a][eabVar.a] >> 16);
        int i2 = eabVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += eabVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= eabVar.d) {
            return true;
        }
        return false;
    }

    public final eab d(int i, int i2) {
        int i3;
        int i4 = this.d;
        h4c h4cVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = lm5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            h4cVar.getClass();
            i4 += i8;
            h4cVar = new xva(h4cVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        h4cVar.getClass();
        return new eab(new xva(h4cVar, i2, i3), i, 0, i4 + i3);
    }

    public final eab e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = lm5.d[i4][i];
        h4c h4cVar = this.b;
        h4cVar.getClass();
        return new eab(new xva(new xva(h4cVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", lm5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
