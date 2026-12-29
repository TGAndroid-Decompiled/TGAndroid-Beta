package defpackage;
public final class e05 {
    public static final e05 h = new e05(4201, 4096, 1);
    public static final e05 i = new e05(1033, 1024, 1);
    public static final e05 j = new e05(67, 64, 1);
    public static final e05 k = new e05(19, 16, 1);
    public static final e05 l = new e05(285, 256, 0);
    public static final e05 m = new e05(301, 256, 1);
    public final int[] a;
    public final int[] b;
    public final f05 c;
    public final f05 d;
    public final short e;
    public final short f;
    public final boolean g;

    public e05(int i2, int i3, int i4) {
        if (i3 >= 2) {
            int i5 = i3 - 1;
            if ((i3 & i5) == 0) {
                this.f = i2;
                this.e = i3;
                this.g = i4;
                this.a = new int[i5 << 1];
                this.b = new int[i3];
                int i6 = 1;
                for (int i7 = 0; i7 < i5; i7++) {
                    if (i6 != 0 && (i7 <= 0 || (i6 != 1 && this.b[i6] == 0))) {
                        int[] iArr = this.a;
                        iArr[i7] = i6;
                        iArr[i7 + i5] = i6;
                        this.b[i6] = i7;
                        i6 <<= 1;
                        if (i6 >= i3) {
                            i6 = (i6 ^ i2) & i5;
                        }
                    } else {
                        throw new IllegalArgumentException("Polynomial 0x" + Integer.toHexString(i2) + " is not primitive for GF(" + i3 + ')');
                    }
                }
                if (i6 == 1) {
                    this.c = new f05(this, new int[]{0});
                    this.d = new f05(this, new int[]{1});
                    return;
                }
                throw new IllegalArgumentException("Polynomial 0x" + Integer.toHexString(i2) + " is not primitive for GF(" + i3 + ')');
            }
        }
        ej6.j(mob.j(i3, "Field size must be a power of 2 >= 2: "));
        throw null;
    }

    public final f05 a(int i2, int i3) {
        if (i2 >= 0) {
            if (i3 == 0) {
                return this.c;
            }
            int[] iArr = new int[i2 + 1];
            iArr[0] = i3;
            return new f05(this, iArr);
        }
        s98.d();
        return null;
    }

    public final int b(int[] iArr, int i2) {
        if (i2 == 0) {
            int i3 = 0;
            for (int i4 : iArr) {
                i3 ^= i4;
            }
            return i3;
        }
        int i5 = iArr[0];
        for (int i6 = 1; i6 < iArr.length; i6++) {
            if (i5 != 0) {
                i5 = this.a[this.b[i5] + i2];
            }
            i5 ^= iArr[i6];
        }
        return i5;
    }

    public final int c(int i2) {
        if (i2 != 0) {
            int i3 = this.b[i2];
            return this.a[(this.e - i3) - 1];
        }
        throw new ArithmeticException();
    }

    public final int d(int i2) {
        if (i2 != 0) {
            return this.b[i2];
        }
        s98.d();
        return 0;
    }

    public final int e(int i2, int i3) {
        if (i2 != 0 && i3 != 0) {
            int[] iArr = this.b;
            return this.a[iArr[i2] + iArr[i3]];
        }
        return 0;
    }

    public final int f(int i2, int i3) {
        if (i2 == 0) {
            return 0;
        }
        return this.a[this.b[i2] + i3];
    }

    public final String toString() {
        return "GF(0x" + Integer.toHexString(this.f) + ',' + ((int) this.e) + ')';
    }
}
