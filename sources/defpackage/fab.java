package defpackage;
public final class fab {
    public static final fab f = new fab(cse.b, 0, 0, 0);
    public final int a;
    public final cse b;
    public final int c;
    public final int d;
    public final byte e;

    public fab(cse cseVar, int i, int i2, int i3) {
        byte b;
        this.b = cseVar;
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

    public final fab a(int i) {
        int i2;
        cse cseVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = qm5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            cseVar.getClass();
            i4 += i7;
            cseVar = new cwa(cseVar, i6, i7);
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
        fab fabVar = new fab(cseVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return fabVar.b(i + 1);
        }
        return fabVar;
    }

    public final fab b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        cse cseVar = this.b;
        cseVar.getClass();
        return new fab(new nk0(cseVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(fab fabVar) {
        int i = this.d + (qm5.b[this.a][fabVar.a] >> 16);
        int i2 = fabVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += fabVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= fabVar.d) {
            return true;
        }
        return false;
    }

    public final fab d(int i, int i2) {
        int i3;
        int i4 = this.d;
        cse cseVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = qm5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            cseVar.getClass();
            i4 += i8;
            cseVar = new cwa(cseVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        cseVar.getClass();
        return new fab(new cwa(cseVar, i2, i3), i, 0, i4 + i3);
    }

    public final fab e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = qm5.d[i4][i];
        cse cseVar = this.b;
        cseVar.getClass();
        return new fab(new cwa(new cwa(cseVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", qm5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
