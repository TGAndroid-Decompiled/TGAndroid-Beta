package defpackage;
public final class n7b {
    public static final n7b f = new n7b(l1c.b, 0, 0, 0);
    public final int a;
    public final l1c b;
    public final int c;
    public final int d;
    public final byte e;

    public n7b(l1c l1cVar, int i, int i2, int i3) {
        byte b;
        this.b = l1cVar;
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

    public final n7b a(int i) {
        int i2;
        l1c l1cVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = ek5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            l1cVar.getClass();
            i4 += i7;
            l1cVar = new hta(l1cVar, i6, i7);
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
        n7b n7bVar = new n7b(l1cVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return n7bVar.b(i + 1);
        }
        return n7bVar;
    }

    public final n7b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        l1c l1cVar = this.b;
        l1cVar.getClass();
        return new n7b(new oj0(l1cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(n7b n7bVar) {
        int i = this.d + (ek5.b[this.a][n7bVar.a] >> 16);
        int i2 = n7bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += n7bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= n7bVar.d) {
            return true;
        }
        return false;
    }

    public final n7b d(int i, int i2) {
        int i3;
        int i4 = this.d;
        l1c l1cVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = ek5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            l1cVar.getClass();
            i4 += i8;
            l1cVar = new hta(l1cVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        l1cVar.getClass();
        return new n7b(new hta(l1cVar, i2, i3), i, 0, i4 + i3);
    }

    public final n7b e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = ek5.d[i4][i];
        l1c l1cVar = this.b;
        l1cVar.getClass();
        return new n7b(new hta(new hta(l1cVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", ek5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
