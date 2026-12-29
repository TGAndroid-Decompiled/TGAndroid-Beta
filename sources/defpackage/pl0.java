package defpackage;

import java.nio.charset.StandardCharsets;
public final class pl0 {
    public final byte[] a;
    public int b;
    public int c;

    public pl0(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
    }

    public final int a() {
        return ((this.a.length - this.b) << 3) - this.c;
    }

    public final int b() {
        int i = this.b;
        byte[] bArr = this.a;
        int i2 = (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
        this.b = i + 4;
        return i2;
    }

    public final int[] c() {
        int g = (int) g();
        int i = this.b + g;
        int[] iArr = new int[Math.max(4, g)];
        int i2 = 0;
        while (this.b < i) {
            iArr[i2] = (int) g();
            i2++;
        }
        int[] iArr2 = new int[i2];
        System.arraycopy(iArr, 0, iArr2, 0, i2);
        return iArr2;
    }

    public final int d(int i) {
        int i2 = 0;
        if (i >= 1 && i <= 32 && i <= a()) {
            int i3 = this.c;
            byte[] bArr = this.a;
            if (i3 > 0) {
                int i4 = 8 - i3;
                int min = Math.min(i, i4);
                int i5 = i4 - min;
                int i6 = this.b;
                int i7 = (bArr[i6] & ((255 >> (8 - min)) << i5)) >> i5;
                i -= min;
                int i8 = this.c + min;
                this.c = i8;
                if (i8 == 8) {
                    this.c = 0;
                    this.b = i6 + 1;
                }
                i2 = i7;
            }
            if (i > 0) {
                while (i >= 8) {
                    int i9 = this.b;
                    i2 = (i2 << 8) | (bArr[i9] & 255);
                    this.b = i9 + 1;
                    i -= 8;
                }
                if (i > 0) {
                    int i10 = 8 - i;
                    int i11 = (i2 << i) | ((bArr[this.b] & ((255 >> i10) << i10)) >> i10);
                    this.c += i;
                    return i11;
                }
                return i2;
            }
            return i2;
        }
        ej6.j(String.valueOf(i));
        return 0;
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 5) {
                        this.b += 4;
                        return;
                    } else {
                        ej6.n(mob.j(i, "wire type "));
                        return;
                    }
                }
                this.b += (int) g();
                return;
            }
            this.b += 8;
            return;
        }
        g();
    }

    public final String f() {
        int g = (int) g();
        String str = new String(this.a, this.b, g, StandardCharsets.UTF_8);
        this.b += g;
        return str;
    }

    public final long g() {
        byte b;
        int i = 0;
        long j = 0;
        while (true) {
            int i2 = this.b;
            if (i2 < this.c) {
                this.b = i2 + 1;
                j |= (b & Byte.MAX_VALUE) << i;
                if ((this.a[i2] & 128) == 0) {
                    return j;
                }
                i += 7;
            } else {
                ej6.n("truncated varint");
                return 0L;
            }
        }
    }

    public pl0(byte[] bArr) {
        this.a = bArr;
    }
}
