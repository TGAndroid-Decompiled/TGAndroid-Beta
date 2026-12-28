package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
public final class td5 {
    public final kf9 a;
    public final sd5 b;
    public final vd5 c;
    public final ud5 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public of9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final rd5 v;
    public final r45 w;

    public td5(kf9 kf9Var, sd5 sd5Var, vd5 vd5Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = Integer.MIN_VALUE;
        this.u = new int[2];
        this.v = new rd5(this, (byte) 0);
        this.w = new r45(this, (byte) 10);
        this.a = kf9Var;
        this.b = sd5Var;
        this.c = vd5Var;
        this.d = new ud5(kf9Var, this);
    }

    public final void a(float f, float f2, int i, int i2) {
        this.r = true;
        try {
            this.b.I(f, f2, i, i2);
        } finally {
            this.r = false;
        }
    }

    public final boolean b(float r12, float r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td5.b(float, float):boolean");
    }

    public final void c() {
        if (this.e != 0) {
            f();
            if (this.e == 3) {
                boolean z = false;
                this.e = (byte) 0;
                this.h = false;
                m();
                int i = this.j;
                if (i != this.f) {
                    z = true;
                }
                this.b.E0(i, z);
            }
        }
    }

    public final void d() {
        int i;
        vd5 vd5Var = this.c;
        if (vd5Var.G > 0.0f) {
            i = vd5Var.w;
        } else {
            i = vd5Var.v;
        }
        if (i > this.g) {
            this.g = i;
            j();
        } else if (!this.h) {
            kf9 kf9Var = this.a;
            int[] iArr = this.m;
            if (vd5Var.h(kf9Var.getHeight(), iArr)) {
                int childCount = kf9Var.getChildCount();
                int i2 = Integer.MAX_VALUE;
                int i3 = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < childCount; i4++) {
                    int d = this.b.d(kf9Var.getChildAt(i4));
                    if (d >= 0) {
                        i2 = Math.min(i2, d);
                        i3 = Math.max(i3, d);
                    }
                }
                if (i2 > iArr[0] || i3 < iArr[1]) {
                    j();
                }
            }
        }
    }

    public final void e() {
        int i;
        int i2 = this.j;
        vd5 vd5Var = this.c;
        o(false, vd5Var.d[i2]);
        this.e = (byte) 3;
        this.g = this.j;
        if (vd5Var.c(0) == this.j) {
            i = 0;
        } else {
            i = 1;
        }
        float a = vd5Var.a(i);
        kf9 kf9Var = this.a;
        int[] iArr = this.m;
        if (vd5Var.h(kf9Var.getHeight(), iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            vd5Var.l(i, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, Integer.MIN_VALUE);
        }
        kf9Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            ud5 ud5Var = this.d;
            if (ud5Var.e == 2) {
                ud5Var.e = (byte) 3;
                ud5Var.g = -1;
                ud5Var.f = -1;
            }
            vd5 vd5Var = this.c;
            this.j = vd5Var.j(vd5Var.B);
            this.e = (byte) 2;
            b = 2;
        }
        if (b == 2) {
            ValueAnimator valueAnimator = this.k;
            if (valueAnimator != null) {
                this.k = null;
                valueAnimator.cancel();
            }
            e();
        }
    }

    public final boolean g() {
        if (this.e != 0) {
            return true;
        }
        return false;
    }

    public final void h() {
        if (!this.r && this.e != 0) {
            this.o = true;
            boolean z = this.p;
            kf9 kf9Var = this.a;
            if (!z) {
                this.p = true;
                kf9Var.postOnAnimation(this.w);
            }
            kf9Var.invalidate();
        }
    }

    public final void i() {
        boolean z = false;
        this.h = false;
        if (this.e == 3) {
            this.e = (byte) 0;
            m();
            int i = this.j;
            if (i != this.f) {
                z = true;
            }
            this.b.E0(i, z);
        }
    }

    public final void j() {
        this.h = true;
        vd5 vd5Var = this.c;
        int[] iArr = this.m;
        int i = 0;
        if (vd5Var.h(this.a.getHeight(), iArr)) {
            int i2 = (iArr[0] + iArr[1]) / 2;
            if (vd5Var.G > 0.0f) {
                i = 1;
            }
            float[] fArr = this.l;
            vd5Var.l(i, i2, fArr);
            a(vd5Var.a(i), fArr[1], this.g, i2);
            return;
        }
        a(vd5.i(vd5Var.a(0), vd5Var.a(1), vd5Var.G), 0.0f, this.g, Integer.MIN_VALUE);
    }

    public final void k() {
        Object obj;
        int m;
        int i;
        int i2;
        int i3;
        if (!this.o) {
            vd5 vd5Var = this.c;
            int i4 = Integer.MIN_VALUE;
            if (vd5Var.v >= 0) {
                if (vd5Var.G < 0.5f) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                int c = vd5Var.c(i2);
                if (i2 == 0) {
                    i3 = vd5Var.A;
                } else {
                    i3 = 0;
                }
                int k = vd5Var.k(c, (Math.max(0, (int) Math.floor((vd5Var.s - vd5Var.a(i2)) / vd5Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((vd5Var.r - vd5Var.H) / vd5Var.E)) - i3)));
                if (vd5Var.j) {
                    if (k == 0) {
                        i4 = -1;
                    } else {
                        k--;
                    }
                }
                ?? r6 = vd5Var.k;
                if (k < r6) {
                    i4 = (-3) - k;
                } else {
                    int i5 = k - (r6 == true ? 1 : 0);
                    if (i5 >= 0 && i5 < vd5Var.l) {
                        i4 = i5;
                    }
                }
            }
            this.s = i4;
            if (i4 >= 0) {
                obj = this.b.q(i4);
            } else {
                obj = null;
            }
            this.t = obj;
            int i6 = this.s;
            for (int i7 = 0; i7 <= 1; i7++) {
                int c2 = vd5Var.c(i7);
                if (vd5Var.v < 0) {
                    m = -1;
                } else {
                    m = vd5Var.m(c2, i6);
                }
                if (m < 0) {
                    i = -1;
                } else {
                    i = m / c2;
                }
                this.u[i7] = i;
            }
        }
    }

    public final void l(int i) {
        this.e = (byte) 2;
        this.j = i;
        vd5 vd5Var = this.c;
        float log = (float) Math.log(vd5Var.B);
        float log2 = (float) Math.log(vd5Var.d[i]);
        float abs = Math.abs(log2 - log);
        if (abs < 0.002f) {
            e();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k = ofFloat;
        ofFloat.setDuration(Math.min(280.0f, (abs * 300.0f) + 160.0f));
        this.k.setInterpolator(new DecelerateInterpolator(1.5f));
        this.k.addUpdateListener(new iz1(this, log, log2, (byte) 5));
        this.k.addListener(new ti4(this, (byte) 8));
        this.k.start();
    }

    public final void m() {
        of9 of9Var = this.n;
        if (of9Var != null) {
            of9Var.a.unregisterObserver(this.v);
            this.n = null;
        }
        this.a.removeCallbacks(this.w);
        this.q = false;
        this.p = false;
        this.o = false;
        this.s = Integer.MIN_VALUE;
        this.t = null;
    }

    public final void n() {
        int i;
        float f;
        if (this.o && this.e != 0) {
            this.o = false;
            vd5 vd5Var = this.c;
            boolean z = vd5Var.j;
            boolean z2 = vd5Var.k;
            int i2 = vd5Var.m;
            sd5 sd5Var = this.b;
            sd5Var.q0(vd5Var);
            if (vd5Var.l > 0 && vd5Var.j == z && vd5Var.k == z2 && vd5Var.m == i2) {
                int i3 = this.s;
                if (i3 >= 0) {
                    Object obj = this.t;
                    if (obj != null) {
                        i3 = sd5Var.d0(obj);
                    } else {
                        i3 = Integer.MIN_VALUE;
                    }
                    if (i3 == Integer.MIN_VALUE) {
                        i3 = Math.min(this.s, vd5Var.l - 1);
                    }
                }
                int i4 = vd5Var.v;
                if (i4 >= 0) {
                    int i5 = vd5Var.w;
                    if (!vd5Var.o) {
                        int[] iArr = this.u;
                        if (iArr[0] >= 0 && iArr[1] >= 0) {
                            i = vd5Var.m(i4, i3);
                        } else {
                            i = -1;
                        }
                        if (i >= 0) {
                            int i6 = (i / i4) - iArr[0];
                            int m = (vd5Var.m(i5, i3) / i5) - iArr[1];
                            vd5Var.x -= vd5Var.n(i4) * i6;
                            vd5Var.y -= vd5Var.n(i5) * m;
                            vd5Var.z -= i6 - m;
                        }
                        float b = vd5Var.b(vd5Var.x, i4);
                        float b2 = vd5Var.b(vd5Var.y, i5);
                        if (b != vd5Var.x || b2 != vd5Var.y) {
                            vd5Var.x = b;
                            vd5Var.y = b2;
                            vd5Var.z = Math.round(((b - b2) * 2.0f) / (vd5Var.n(i5) + vd5Var.n(i4)));
                        }
                        if (vd5Var.t == i4) {
                            f = vd5Var.x;
                        } else {
                            f = vd5Var.y;
                        }
                        vd5Var.u = f;
                    }
                    vd5Var.o(vd5Var.B);
                }
                k();
                return;
            }
            this.q = true;
        }
    }

    public final void o(boolean z, float f) {
        n();
        this.c.o(f);
        k();
        if (z) {
            d();
        }
        this.a.invalidate();
        this.b.F();
    }

    public td5(lqa lqaVar, sd5 sd5Var, int[] iArr) {
        this(lqaVar, sd5Var, new vd5(iArr));
    }
}
