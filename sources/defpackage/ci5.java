package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
public final class ci5 {
    public final un9 a;
    public final bi5 b;
    public final ei5 c;
    public final di5 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public zn9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final ai5 v;
    public final w85 w;

    public ci5(un9 un9Var, bi5 bi5Var, ei5 ei5Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = Integer.MIN_VALUE;
        this.u = new int[2];
        this.v = new ai5(this, (byte) 0);
        this.w = new w85(this, (byte) 10);
        this.a = un9Var;
        this.b = bi5Var;
        this.c = ei5Var;
        this.d = new di5(un9Var, this);
    }

    public final void a(float f, float f2, int i, int i2) {
        this.r = true;
        try {
            this.b.v(f, f2, i, i2);
        } finally {
            this.r = false;
        }
    }

    public final boolean b(float r12, float r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci5.b(float, float):boolean");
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
                this.b.T(i, z);
            }
        }
    }

    public final void d() {
        int i;
        ei5 ei5Var = this.c;
        if (ei5Var.G > 0.0f) {
            i = ei5Var.w;
        } else {
            i = ei5Var.v;
        }
        if (i > this.g) {
            this.g = i;
            j();
        } else if (!this.h) {
            un9 un9Var = this.a;
            int[] iArr = this.m;
            if (ei5Var.h(un9Var.getHeight(), iArr)) {
                int childCount = un9Var.getChildCount();
                int i2 = Integer.MAX_VALUE;
                int i3 = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < childCount; i4++) {
                    int c = this.b.c(un9Var.getChildAt(i4));
                    if (c >= 0) {
                        i2 = Math.min(i2, c);
                        i3 = Math.max(i3, c);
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
        ei5 ei5Var = this.c;
        o(false, ei5Var.d[i2]);
        this.e = (byte) 3;
        this.g = this.j;
        if (ei5Var.c(0) == this.j) {
            i = 0;
        } else {
            i = 1;
        }
        float a = ei5Var.a(i);
        un9 un9Var = this.a;
        int[] iArr = this.m;
        if (ei5Var.h(un9Var.getHeight(), iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            ei5Var.l(i, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, Integer.MIN_VALUE);
        }
        un9Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            di5 di5Var = this.d;
            if (di5Var.e == 2) {
                di5Var.e = (byte) 3;
                di5Var.g = -1;
                di5Var.f = -1;
            }
            ei5 ei5Var = this.c;
            this.j = ei5Var.j(ei5Var.B);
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
            un9 un9Var = this.a;
            if (!z) {
                this.p = true;
                un9Var.postOnAnimation(this.w);
            }
            un9Var.invalidate();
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
            this.b.T(i, z);
        }
    }

    public final void j() {
        this.h = true;
        ei5 ei5Var = this.c;
        int[] iArr = this.m;
        int i = 0;
        if (ei5Var.h(this.a.getHeight(), iArr)) {
            int i2 = (iArr[0] + iArr[1]) / 2;
            if (ei5Var.G > 0.0f) {
                i = 1;
            }
            float[] fArr = this.l;
            ei5Var.l(i, i2, fArr);
            a(ei5Var.a(i), fArr[1], this.g, i2);
            return;
        }
        a(ei5.i(ei5Var.a(0), ei5Var.a(1), ei5Var.G), 0.0f, this.g, Integer.MIN_VALUE);
    }

    public final void k() {
        Object obj;
        int m;
        int i;
        int i2;
        int i3;
        if (!this.o) {
            ei5 ei5Var = this.c;
            int i4 = Integer.MIN_VALUE;
            if (ei5Var.v >= 0) {
                if (ei5Var.G < 0.5f) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                int c = ei5Var.c(i2);
                if (i2 == 0) {
                    i3 = ei5Var.A;
                } else {
                    i3 = 0;
                }
                int k = ei5Var.k(c, (Math.max(0, (int) Math.floor((ei5Var.s - ei5Var.a(i2)) / ei5Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((ei5Var.r - ei5Var.H) / ei5Var.E)) - i3)));
                if (ei5Var.j) {
                    if (k == 0) {
                        i4 = -1;
                    } else {
                        k--;
                    }
                }
                ?? r6 = ei5Var.k;
                if (k < r6) {
                    i4 = (-3) - k;
                } else {
                    int i5 = k - (r6 == true ? 1 : 0);
                    if (i5 >= 0 && i5 < ei5Var.l) {
                        i4 = i5;
                    }
                }
            }
            this.s = i4;
            if (i4 >= 0) {
                obj = this.b.o(i4);
            } else {
                obj = null;
            }
            this.t = obj;
            int i6 = this.s;
            for (int i7 = 0; i7 <= 1; i7++) {
                int c2 = ei5Var.c(i7);
                if (ei5Var.v < 0) {
                    m = -1;
                } else {
                    m = ei5Var.m(c2, i6);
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
        ei5 ei5Var = this.c;
        float log = (float) Math.log(ei5Var.B);
        float log2 = (float) Math.log(ei5Var.d[i]);
        float abs = Math.abs(log2 - log);
        if (abs < 0.002f) {
            e();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k = ofFloat;
        ofFloat.setDuration(Math.min(280.0f, (abs * 300.0f) + 160.0f));
        this.k.setInterpolator(new DecelerateInterpolator(1.5f));
        this.k.addUpdateListener(new i12(this, log, log2, (byte) 5));
        this.k.addListener(new qo4(this, (byte) 7));
        this.k.start();
    }

    public final void m() {
        zn9 zn9Var = this.n;
        if (zn9Var != null) {
            zn9Var.a.unregisterObserver(this.v);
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
            ei5 ei5Var = this.c;
            boolean z = ei5Var.j;
            boolean z2 = ei5Var.k;
            int i2 = ei5Var.m;
            bi5 bi5Var = this.b;
            bi5Var.K(ei5Var);
            if (ei5Var.l > 0 && ei5Var.j == z && ei5Var.k == z2 && ei5Var.m == i2) {
                int i3 = this.s;
                if (i3 >= 0) {
                    Object obj = this.t;
                    if (obj != null) {
                        i3 = bi5Var.I(obj);
                    } else {
                        i3 = Integer.MIN_VALUE;
                    }
                    if (i3 == Integer.MIN_VALUE) {
                        i3 = Math.min(this.s, ei5Var.l - 1);
                    }
                }
                int i4 = ei5Var.v;
                if (i4 >= 0) {
                    int i5 = ei5Var.w;
                    if (!ei5Var.o) {
                        int[] iArr = this.u;
                        if (iArr[0] >= 0 && iArr[1] >= 0) {
                            i = ei5Var.m(i4, i3);
                        } else {
                            i = -1;
                        }
                        if (i >= 0) {
                            int i6 = (i / i4) - iArr[0];
                            int m = (ei5Var.m(i5, i3) / i5) - iArr[1];
                            ei5Var.x -= ei5Var.n(i4) * i6;
                            ei5Var.y -= ei5Var.n(i5) * m;
                            ei5Var.z -= i6 - m;
                        }
                        float b = ei5Var.b(ei5Var.x, i4);
                        float b2 = ei5Var.b(ei5Var.y, i5);
                        if (b != ei5Var.x || b2 != ei5Var.y) {
                            ei5Var.x = b;
                            ei5Var.y = b2;
                            ei5Var.z = Math.round(((b - b2) * 2.0f) / (ei5Var.n(i5) + ei5Var.n(i4)));
                        }
                        if (ei5Var.t == i4) {
                            f = ei5Var.x;
                        } else {
                            f = ei5Var.y;
                        }
                        ei5Var.u = f;
                    }
                    ei5Var.o(ei5Var.B);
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
        this.b.t();
    }

    public ci5(q0b q0bVar, bi5 bi5Var, int[] iArr) {
        this(q0bVar, bi5Var, new ei5(iArr));
    }
}
