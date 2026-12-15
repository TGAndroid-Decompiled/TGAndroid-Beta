package defpackage;
public final class hc5 {
    public float A;
    public float B;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public float l;
    public float m;
    public float n;
    public float o;
    public int p;
    public float q;
    public float s;
    public float t;
    public int u;
    public int v;
    public float w;
    public float x;
    public float y;
    public float z;
    public int r = -1;
    public final int[] a = new int[7];
    public final int[] b = new int[7];
    public final int[] c = new int[7];
    public final int[] d = new int[7];
    public final int[] e = new int[7];

    public static float g(float f, float f2, float f3) {
        return io4.z(f2, f, f3, f);
    }

    public final float a(int i) {
        float f = this.B;
        if (i == 0) {
            return (this.u * this.y) + f;
        }
        return f;
    }

    public final float b(float f, int i) {
        int i2;
        float f2 = this.m;
        if (i < 1) {
            i2 = 0;
        } else {
            boolean z = this.g;
            i2 = ((((n(i) ? 1 : 0) + (((z ? 1 : 0) + this.h) + (this.f ? 1 : 0))) + i) - 1) / i;
        }
        float j = f2 - (((j(i) * i2) + this.e[i]) + this.j);
        if (f < j) {
            f = j;
        }
        float f3 = this.l;
        if (f > f3) {
            return f3;
        }
        return f;
    }

    public final int c(int i) {
        int i2 = this.r;
        if (i == 0) {
            return i2;
        }
        return i2 + 1;
    }

    public final int d(int r7, int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc5.d(int, int):int");
    }

    public final float e() {
        int i = this.r;
        int[] iArr = this.c;
        return g(iArr[i], iArr[i + 1], this.z);
    }

    public final boolean f(float r13, int[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc5.f(float, int[]):boolean");
    }

    public final int h(float f) {
        float f2 = Float.MAX_VALUE;
        int i = 2;
        for (int i2 = 2; i2 <= 6; i2++) {
            float abs = Math.abs((float) Math.log(f / this.a[i2]));
            if (abs < f2) {
                i = i2;
                f2 = abs;
            }
        }
        return i;
    }

    public final int i(int i, int i2) {
        boolean z = this.g;
        int max = Math.max(0, Math.min(((n(i) ? 1 : 0) + (((z ? 1 : 0) + this.h) + (this.f ? 1 : 0))) - 1, i2));
        if (n(i)) {
            if (max == i) {
                return 0;
            }
            if (max > i) {
                return max - 1;
            }
            return max;
        }
        return max;
    }

    public final float j(int i) {
        return this.a[i] + this.b[i];
    }

    public final boolean k(int i, int i2, float[] fArr) {
        int i3;
        int i4;
        int i5 = 0;
        if (i2 == -2) {
            if (this.i <= 0) {
                return false;
            }
            fArr[0] = e();
            float f = this.B;
            if (i == 0) {
                i5 = this.u;
            }
            fArr[1] = ((i5 * this.y) + f) - this.i;
            return true;
        }
        int c = c(i);
        int l = l(c, i2);
        if (l < 0) {
            return false;
        }
        int i6 = l / c;
        int i7 = l % c;
        if (i == 0) {
            i3 = this.u;
            i4 = this.v;
        } else {
            i3 = 0;
            i4 = 0;
        }
        float f2 = this.A;
        float f3 = this.y;
        fArr[0] = ((i7 + i4) * f3) + f2;
        fArr[1] = ((i6 + i3) * f3) + this.B;
        return true;
    }

    public final int l(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc5.l(int, int):int");
    }

    public final void m(float f) {
        float f2;
        int[] iArr;
        float f3;
        int i;
        float f4;
        int i2;
        int i3;
        int i4;
        int round;
        int i5;
        int i6;
        float b;
        float f5;
        int[] iArr2 = this.a;
        int i7 = 6;
        float max = Math.max(iArr2[6], Math.min(iArr2[2], f));
        this.w = max;
        while (true) {
            int i8 = this.r;
            int[] iArr3 = this.c;
            if (i8 < 0) {
                int i9 = this.p;
                if (max <= iArr2[i9] && i9 != i7) {
                    i3 = i9;
                } else {
                    i3 = i9 - 1;
                }
                this.r = i3;
                int i10 = i3 + 1;
                if (i9 == i3) {
                    i4 = i10;
                } else {
                    i4 = i3;
                }
                if (this.f) {
                    round = 0;
                } else {
                    round = Math.round(Math.max(0.0f, Math.min(1.0f, (this.n - iArr3[i3]) / Math.max(1, this.d[i3]))));
                }
                this.v = round;
                if (this.k) {
                    this.u = 0;
                    b = this.q;
                    f2 = max;
                    iArr = iArr3;
                } else {
                    float j = j(this.p);
                    float B = zu2.B(this.o, this.q, j, 0.0f);
                    iArr = iArr3;
                    int floor = (int) Math.floor(B);
                    int i11 = this.p;
                    float f6 = (this.n - iArr[i11]) / j;
                    f2 = max;
                    int max2 = Math.max(0, Math.min(i11 - 1, (int) Math.floor(f6)));
                    int i12 = this.p;
                    int i13 = i(i12, (floor * i12) + max2);
                    if (n(i4) && i13 >= i4) {
                        i13++;
                    }
                    int i14 = i13 / i4;
                    if (this.p == i3) {
                        i6 = i14;
                        i5 = floor;
                    } else {
                        i5 = i14;
                        i6 = floor;
                    }
                    this.u = i6 - i5;
                    float j2 = this.o - (j(i4) * ((B - floor) + i14));
                    b = b(j2, i4);
                    if (b != j2) {
                        int i15 = this.p;
                        float f7 = this.q;
                        if (i15 == i3) {
                            f5 = f7;
                            f7 = b;
                        } else {
                            f5 = b;
                        }
                        this.u = Math.round(((f5 - f7) * 2.0f) / (j(i10) + j(i3)));
                    }
                }
                if (this.p == i3) {
                    this.s = this.q;
                    this.t = b;
                } else {
                    this.s = b;
                    this.t = this.q;
                }
            } else {
                f2 = max;
                iArr = iArr3;
            }
            int i16 = this.r;
            f3 = iArr2[i16];
            if (f2 > f3 && i16 > 2) {
                this.p = i16;
                this.q = this.s;
                this.r = -1;
                max = f2;
                i7 = 6;
            } else {
                int i17 = i16 + 1;
                i = iArr2[i17];
                if (f2 >= i || i17 >= 6) {
                    break;
                }
                this.p = i17;
                this.q = this.t;
                this.r = -1;
                i7 = 6;
                max = f2;
            }
        }
        float f8 = i;
        if (f3 > f8) {
            f4 = Math.max(0.0f, Math.min(1.0f, (f3 - f2) / (f3 - f8)));
        } else {
            f4 = 0.0f;
        }
        this.z = f4;
        int i18 = this.r;
        int[] iArr4 = this.b;
        float g = g(iArr4[i18], iArr4[i18 + 1], f4);
        this.x = g;
        this.y = f2 + g;
        this.A = g(iArr[i2] - (j(this.r) * this.v), iArr[this.r + 1], this.z);
        this.B = g(this.s - (j(this.r) * this.u), this.t, this.z);
    }

    public final boolean n(int i) {
        if (this.f) {
            boolean z = this.g;
            if ((z ? 1 : 0) + this.h + 1 > i) {
                return true;
            }
            return false;
        }
        return false;
    }
}
