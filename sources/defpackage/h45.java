package defpackage;
public final class h45 {
    public static final h45 h = new h45(4201, 4096, 1);
    public static final h45 i = new h45(1033, 1024, 1);
    public static final h45 j = new h45(67, 64, 1);
    public static final h45 k = new h45(19, 16, 1);
    public static final h45 l = new h45(285, 256, 0);
    public static final h45 m = new h45(301, 256, 1);
    public final int[] a;
    public final int[] b;
    public final i45 c;
    public final i45 d;
    public final short e;
    public final short f;
    public final boolean g;

    public h45(int i2, int i3, int i4) {
        this.f = i2;
        this.e = i3;
        this.g = i4;
        this.a = new int[i3];
        this.b = new int[i3];
        int i5 = 1;
        for (int i6 = 0; i6 < i3; i6++) {
            this.a[i6] = i5;
            i5 <<= 1;
            if (i5 >= i3) {
                i5 = (i5 ^ i2) & (i3 - 1);
            }
        }
        for (int i7 = 0; i7 < i3 - 1; i7++) {
            this.b[this.a[i7]] = i7;
        }
        this.c = new i45(this, new int[]{0});
        this.d = new i45(this, new int[]{1});
    }

    public final i45 a(int i2, int i3) {
        if (i2 >= 0) {
            if (i3 == 0) {
                return this.c;
            }
            int[] iArr = new int[i2 + 1];
            iArr[0] = i3;
            return new i45(this, iArr);
        }
        qe8.d();
        return null;
    }

    public final int b(int i2) {
        if (i2 != 0) {
            int i3 = this.b[i2];
            return this.a[(this.e - i3) - 1];
        }
        throw new ArithmeticException();
    }

    public final int c(int i2, int i3) {
        if (i2 != 0 && i3 != 0) {
            int[] iArr = this.b;
            return this.a[(iArr[i2] + iArr[i3]) % (this.e - 1)];
        }
        return 0;
    }

    public final String toString() {
        return "GF(0x" + Integer.toHexString(this.f) + ',' + ((int) this.e) + ')';
    }
}
