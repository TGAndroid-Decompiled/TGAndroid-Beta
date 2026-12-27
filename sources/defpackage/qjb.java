package defpackage;
public final class qjb {
    public static final qjb f = new qjb(ayd.b, 0, 0, 0);
    public final int a;
    public final ayd b;
    public final int c;
    public final int d;
    public final byte e;

    public qjb(ayd aydVar, int i, int i2, int i3) {
        byte b;
        this.b = aydVar;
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

    public final qjb a(int i) {
        int i2;
        ayd aydVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = ds5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            aydVar.getClass();
            i4 += i7;
            aydVar = new j5b(aydVar, i6, i7);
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
        qjb qjbVar = new qjb(aydVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return qjbVar.b(i + 1);
        }
        return qjbVar;
    }

    public final qjb b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        ayd aydVar = this.b;
        aydVar.getClass();
        return new qjb(new hl0(aydVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(qjb qjbVar) {
        int i = this.d + (ds5.b[this.a][qjbVar.a] >> 16);
        int i2 = qjbVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += qjbVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= qjbVar.d) {
            return true;
        }
        return false;
    }

    public final qjb d(int i, int i2) {
        int i3;
        int i4 = this.d;
        ayd aydVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = ds5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            aydVar.getClass();
            i4 += i8;
            aydVar = new j5b(aydVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        aydVar.getClass();
        return new qjb(new j5b(aydVar, i2, i3), i, 0, i4 + i3);
    }

    public final qjb e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = ds5.d[i4][i];
        ayd aydVar = this.b;
        aydVar.getClass();
        return new qjb(new j5b(new j5b(aydVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", ds5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
