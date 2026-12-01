package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class iv4 {
    public int a;
    public int b;
    public int c;
    public int d = 0;
    public Serializable e;

    public iv4(byte[] bArr, int i, int i2) {
        this.e = bArr;
        this.b = i;
        this.c = i;
        this.a = i2;
        b();
    }

    public final void a(int i, int i2, int i3) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.d += i3;
                }
            } else {
                this.c += i3;
            }
        } else {
            this.b += i3;
        }
        int i4 = this.a;
        if (i4 > 0) {
            int i5 = (i4 - 1) * 3;
            int[] iArr = (int[]) this.e;
            if (iArr[i5] == i) {
                int i6 = i5 + 1;
                if (i == 0) {
                    if (iArr[i6] == i2) {
                        int i7 = i5 + 2;
                        iArr[i7] = iArr[i7] + i3;
                        return;
                    }
                } else {
                    int i8 = iArr[i6];
                    int i9 = i5 + 2;
                    int i10 = iArr[i9];
                    if (i8 + i10 == i2) {
                        iArr[i9] = i10 + i3;
                        return;
                    }
                }
            }
        }
        int i11 = (i4 + 1) * 3;
        int[] iArr2 = (int[]) this.e;
        int length = iArr2.length;
        int[] iArr3 = iArr2;
        if (i11 > length) {
            ?? copyOf = Arrays.copyOf(iArr2, iArr2.length << 1);
            this.e = copyOf;
            iArr3 = copyOf;
        }
        int i12 = this.a;
        int i13 = i12 * 3;
        iArr3[i13] = i;
        iArr3[i13 + 1] = i2;
        iArr3[i13 + 2] = i3;
        this.a = i12 + 1;
    }

    public final void b() {
        boolean z;
        int i;
        int i2 = this.c;
        if (i2 >= 0 && (i2 < (i = this.a) || (i2 == i && this.d == 0))) {
            z = true;
        } else {
            z = false;
        }
        y1f.p(z);
    }

    public final boolean c(int i) {
        int i2 = this.c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.d + i) - (i3 << 3);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 > this.a) {
                break;
            } else if (j(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.a;
        if (i4 < i6 || (i4 == i6 && i5 == 0)) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        boolean z;
        int i = this.c;
        int i2 = this.d;
        int i3 = 0;
        while (this.c < this.a && !e()) {
            i3++;
        }
        if (this.c == this.a) {
            z = true;
        } else {
            z = false;
        }
        this.c = i;
        this.d = i2;
        if (z || !c((i3 << 1) + 1)) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        boolean z;
        if ((((byte[]) this.e)[this.c] & (128 >> this.d)) != 0) {
            z = true;
        } else {
            z = false;
        }
        k();
        return z;
    }

    public final int f(int i) {
        int i2;
        int i3;
        this.d += i;
        int i4 = 0;
        while (true) {
            i2 = this.d;
            i3 = 2;
            if (i2 <= 8) {
                break;
            }
            int i5 = i2 - 8;
            this.d = i5;
            int i6 = this.c;
            i4 |= (((byte[]) this.e)[i6] & 255) << i5;
            if (!j(i6 + 1)) {
                i3 = 1;
            }
            this.c = i6 + i3;
        }
        int i7 = this.c;
        int i8 = (i4 | ((((byte[]) this.e)[i7] & 255) >> (8 - i2))) & ((-1) >>> (32 - i));
        if (i2 == 8) {
            this.d = 0;
            if (!j(i7 + 1)) {
                i3 = 1;
            }
            this.c = i7 + i3;
        }
        b();
        return i8;
    }

    public final int g() {
        int i = 0;
        int i2 = 0;
        while (!e()) {
            i2++;
        }
        int i3 = (1 << i2) - 1;
        if (i2 > 0) {
            i = f(i2);
        }
        return i3 + i;
    }

    public final int h() {
        int i;
        int g = g();
        if (g % 2 == 0) {
            i = -1;
        } else {
            i = 1;
        }
        return ((g + 1) / 2) * i;
    }

    public final long i() {
        int i = this.c;
        if (i != 0) {
            int i2 = this.a;
            long j = ((long[]) this.e)[i2];
            this.a = (i2 + 1) & this.d;
            this.c = i - 1;
            return j;
        }
        a95.m();
        return 0L;
    }

    public final boolean j(int i) {
        int i2 = i - 2;
        if (this.b <= i2 && i < this.a) {
            byte[] bArr = (byte[]) this.e;
            if (bArr[i] == 3 && bArr[i2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void k() {
        int i = 1;
        int i2 = this.d + 1;
        this.d = i2;
        if (i2 == 8) {
            this.d = 0;
            int i3 = this.c;
            if (j(i3 + 1)) {
                i = 2;
            }
            this.c = i3 + i;
        }
        b();
    }

    public final void l(int i) {
        int i2 = this.c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.c = i4;
        int i5 = (i - (i3 << 3)) + this.d;
        this.d = i5;
        if (i5 > 7) {
            this.c = i4 + 1;
            this.d = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 <= this.c) {
                if (j(i2)) {
                    this.c++;
                    i2 += 2;
                }
            } else {
                b();
                return;
            }
        }
    }
}
