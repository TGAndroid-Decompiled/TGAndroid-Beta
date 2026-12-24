package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
public final class pc5 {
    public final bi9 a;
    public final oc5 b;
    public final rc5 c;
    public final qc5 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public gi9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final nc5 v;
    public final ya5 w;

    public pc5(bi9 bi9Var, oc5 oc5Var, rc5 rc5Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = Integer.MIN_VALUE;
        this.u = new int[2];
        this.v = new nc5(this, (byte) 0);
        this.w = new ya5(this, (byte) 2);
        this.a = bi9Var;
        this.b = oc5Var;
        this.c = rc5Var;
        this.d = new qc5(bi9Var, this);
    }

    public final void a(float f, float f2, int i, int i2) {
        this.r = true;
        try {
            this.b.y(f, f2, i, i2);
        } finally {
            this.r = false;
        }
    }

    public final boolean b(float r12, float r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc5.b(float, float):boolean");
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
                this.b.W(i, z);
            }
        }
    }

    public final void d() {
        int i;
        rc5 rc5Var = this.c;
        if (rc5Var.G > 0.0f) {
            i = rc5Var.w;
        } else {
            i = rc5Var.v;
        }
        if (i > this.g) {
            this.g = i;
            j();
        } else if (!this.h) {
            bi9 bi9Var = this.a;
            int[] iArr = this.m;
            if (rc5Var.h(bi9Var.getHeight(), iArr)) {
                int childCount = bi9Var.getChildCount();
                int i2 = Integer.MAX_VALUE;
                int i3 = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < childCount; i4++) {
                    int d = this.b.d(bi9Var.getChildAt(i4));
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
        rc5 rc5Var = this.c;
        o(false, rc5Var.d[i2]);
        this.e = (byte) 3;
        this.g = this.j;
        if (rc5Var.c(0) == this.j) {
            i = 0;
        } else {
            i = 1;
        }
        float a = rc5Var.a(i);
        bi9 bi9Var = this.a;
        int[] iArr = this.m;
        if (rc5Var.h(bi9Var.getHeight(), iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            rc5Var.l(i, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, Integer.MIN_VALUE);
        }
        bi9Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            qc5 qc5Var = this.d;
            if (qc5Var.e == 2) {
                qc5Var.e = (byte) 3;
                qc5Var.g = -1;
                qc5Var.f = -1;
            }
            rc5 rc5Var = this.c;
            this.j = rc5Var.j(rc5Var.B);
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
            bi9 bi9Var = this.a;
            if (!z) {
                this.p = true;
                bi9Var.postOnAnimation(this.w);
            }
            bi9Var.invalidate();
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
            this.b.W(i, z);
        }
    }

    public final void j() {
        this.h = true;
        rc5 rc5Var = this.c;
        int[] iArr = this.m;
        int i = 0;
        if (rc5Var.h(this.a.getHeight(), iArr)) {
            int i2 = (iArr[0] + iArr[1]) / 2;
            if (rc5Var.G > 0.0f) {
                i = 1;
            }
            float[] fArr = this.l;
            rc5Var.l(i, i2, fArr);
            a(rc5Var.a(i), fArr[1], this.g, i2);
            return;
        }
        a(rc5.i(rc5Var.a(0), rc5Var.a(1), rc5Var.G), 0.0f, this.g, Integer.MIN_VALUE);
    }

    public final void k() {
        Object obj;
        int m;
        int i;
        int i2;
        int i3;
        if (!this.o) {
            rc5 rc5Var = this.c;
            int i4 = Integer.MIN_VALUE;
            if (rc5Var.v >= 0) {
                if (rc5Var.G < 0.5f) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                int c = rc5Var.c(i2);
                if (i2 == 0) {
                    i3 = rc5Var.A;
                } else {
                    i3 = 0;
                }
                int k = rc5Var.k(c, (Math.max(0, (int) Math.floor((rc5Var.s - rc5Var.a(i2)) / rc5Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((rc5Var.r - rc5Var.H) / rc5Var.E)) - i3)));
                if (rc5Var.j) {
                    if (k == 0) {
                        i4 = -1;
                    } else {
                        k--;
                    }
                }
                ?? r6 = rc5Var.k;
                if (k < r6) {
                    i4 = (-3) - k;
                } else {
                    int i5 = k - (r6 == true ? 1 : 0);
                    if (i5 >= 0 && i5 < rc5Var.l) {
                        i4 = i5;
                    }
                }
            }
            this.s = i4;
            if (i4 >= 0) {
                obj = this.b.n(i4);
            } else {
                obj = null;
            }
            this.t = obj;
            int i6 = this.s;
            for (int i7 = 0; i7 <= 1; i7++) {
                int c2 = rc5Var.c(i7);
                if (rc5Var.v < 0) {
                    m = -1;
                } else {
                    m = rc5Var.m(c2, i6);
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
        rc5 rc5Var = this.c;
        float log = (float) Math.log(rc5Var.B);
        float log2 = (float) Math.log(rc5Var.d[i]);
        float abs = Math.abs(log2 - log);
        if (abs < 0.002f) {
            e();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k = ofFloat;
        ofFloat.setDuration(Math.min(280.0f, (abs * 300.0f) + 160.0f));
        this.k.setInterpolator(new DecelerateInterpolator(1.5f));
        this.k.addUpdateListener(new gz1(this, log, log2, (byte) 5));
        this.k.addListener(new xx4(this, (byte) 4));
        this.k.start();
    }

    public final void m() {
        gi9 gi9Var = this.n;
        if (gi9Var != null) {
            gi9Var.a.unregisterObserver(this.v);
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
            rc5 rc5Var = this.c;
            boolean z = rc5Var.j;
            boolean z2 = rc5Var.k;
            int i2 = rc5Var.m;
            oc5 oc5Var = this.b;
            oc5Var.Q(rc5Var);
            if (rc5Var.l > 0 && rc5Var.j == z && rc5Var.k == z2 && rc5Var.m == i2) {
                int i3 = this.s;
                if (i3 >= 0) {
                    Object obj = this.t;
                    if (obj != null) {
                        i3 = oc5Var.P(obj);
                    } else {
                        i3 = Integer.MIN_VALUE;
                    }
                    if (i3 == Integer.MIN_VALUE) {
                        i3 = Math.min(this.s, rc5Var.l - 1);
                    }
                }
                int i4 = rc5Var.v;
                if (i4 >= 0) {
                    int i5 = rc5Var.w;
                    if (!rc5Var.o) {
                        int[] iArr = this.u;
                        if (iArr[0] >= 0 && iArr[1] >= 0) {
                            i = rc5Var.m(i4, i3);
                        } else {
                            i = -1;
                        }
                        if (i >= 0) {
                            int i6 = (i / i4) - iArr[0];
                            int m = (rc5Var.m(i5, i3) / i5) - iArr[1];
                            rc5Var.x -= rc5Var.n(i4) * i6;
                            rc5Var.y -= rc5Var.n(i5) * m;
                            rc5Var.z -= i6 - m;
                        }
                        float b = rc5Var.b(rc5Var.x, i4);
                        float b2 = rc5Var.b(rc5Var.y, i5);
                        if (b != rc5Var.x || b2 != rc5Var.y) {
                            rc5Var.x = b;
                            rc5Var.y = b2;
                            rc5Var.z = Math.round(((b - b2) * 2.0f) / (rc5Var.n(i5) + rc5Var.n(i4)));
                        }
                        if (rc5Var.t == i4) {
                            f = rc5Var.x;
                        } else {
                            f = rc5Var.y;
                        }
                        rc5Var.u = f;
                    }
                    rc5Var.o(rc5Var.B);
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
        this.b.w();
    }

    public pc5(aua auaVar, oc5 oc5Var, int[] iArr) {
        this(auaVar, oc5Var, new rc5(iArr));
    }
}
