package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
public final class bb5 {
    public final rb9 a;
    public final ab5 b;
    public final db5 c;
    public final cb5 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public vb9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final za5 v;
    public final u65 w;

    public bb5(rb9 rb9Var, ab5 ab5Var, db5 db5Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = Integer.MIN_VALUE;
        this.u = new int[2];
        this.v = new za5(this, (byte) 0);
        this.w = new u65(this, (byte) 7);
        this.a = rb9Var;
        this.b = ab5Var;
        this.c = db5Var;
        this.d = new cb5(rb9Var, this);
    }

    public final void a(float f, float f2, int i, int i2) {
        this.r = true;
        try {
            this.b.n0(f, f2, i, i2);
        } finally {
            this.r = false;
        }
    }

    public final boolean b(float r12, float r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb5.b(float, float):boolean");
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
                this.b.h2(i, z);
            }
        }
    }

    public final void d() {
        int i;
        db5 db5Var = this.c;
        if (db5Var.G > 0.0f) {
            i = db5Var.w;
        } else {
            i = db5Var.v;
        }
        if (i > this.g) {
            this.g = i;
            j();
        } else if (!this.h) {
            rb9 rb9Var = this.a;
            int[] iArr = this.m;
            if (db5Var.h(rb9Var.getHeight(), iArr)) {
                int childCount = rb9Var.getChildCount();
                int i2 = Integer.MAX_VALUE;
                int i3 = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < childCount; i4++) {
                    int b = this.b.b(rb9Var.getChildAt(i4));
                    if (b >= 0) {
                        i2 = Math.min(i2, b);
                        i3 = Math.max(i3, b);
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
        db5 db5Var = this.c;
        o(false, db5Var.d[i2]);
        this.e = (byte) 3;
        this.g = this.j;
        if (db5Var.c(0) == this.j) {
            i = 0;
        } else {
            i = 1;
        }
        float a = db5Var.a(i);
        rb9 rb9Var = this.a;
        int[] iArr = this.m;
        if (db5Var.h(rb9Var.getHeight(), iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            db5Var.l(i, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, Integer.MIN_VALUE);
        }
        rb9Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            cb5 cb5Var = this.d;
            if (cb5Var.e == 2) {
                cb5Var.e = (byte) 3;
                cb5Var.g = -1;
                cb5Var.f = -1;
            }
            db5 db5Var = this.c;
            this.j = db5Var.j(db5Var.B);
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
            rb9 rb9Var = this.a;
            if (!z) {
                this.p = true;
                rb9Var.postOnAnimation(this.w);
            }
            rb9Var.invalidate();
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
            this.b.h2(i, z);
        }
    }

    public final void j() {
        this.h = true;
        db5 db5Var = this.c;
        int[] iArr = this.m;
        int i = 0;
        if (db5Var.h(this.a.getHeight(), iArr)) {
            int i2 = (iArr[0] + iArr[1]) / 2;
            if (db5Var.G > 0.0f) {
                i = 1;
            }
            float[] fArr = this.l;
            db5Var.l(i, i2, fArr);
            a(db5Var.a(i), fArr[1], this.g, i2);
            return;
        }
        a(db5.i(db5Var.a(0), db5Var.a(1), db5Var.G), 0.0f, this.g, Integer.MIN_VALUE);
    }

    public final void k() {
        Object obj;
        int m;
        int i;
        int i2;
        int i3;
        if (!this.o) {
            db5 db5Var = this.c;
            int i4 = Integer.MIN_VALUE;
            if (db5Var.v >= 0) {
                if (db5Var.G < 0.5f) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                int c = db5Var.c(i2);
                if (i2 == 0) {
                    i3 = db5Var.A;
                } else {
                    i3 = 0;
                }
                int k = db5Var.k(c, (Math.max(0, (int) Math.floor((db5Var.s - db5Var.a(i2)) / db5Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((db5Var.r - db5Var.H) / db5Var.E)) - i3)));
                if (db5Var.j) {
                    if (k == 0) {
                        i4 = -1;
                    } else {
                        k--;
                    }
                }
                ?? r6 = db5Var.k;
                if (k < r6) {
                    i4 = (-3) - k;
                } else {
                    int i5 = k - (r6 == true ? 1 : 0);
                    if (i5 >= 0 && i5 < db5Var.l) {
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
                int c2 = db5Var.c(i7);
                if (db5Var.v < 0) {
                    m = -1;
                } else {
                    m = db5Var.m(c2, i6);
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
        db5 db5Var = this.c;
        float log = (float) Math.log(db5Var.B);
        float log2 = (float) Math.log(db5Var.d[i]);
        float abs = Math.abs(log2 - log);
        if (abs < 0.002f) {
            e();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k = ofFloat;
        ofFloat.setDuration(Math.min(280.0f, (abs * 300.0f) + 160.0f));
        this.k.setInterpolator(new DecelerateInterpolator(1.5f));
        this.k.addUpdateListener(new hy1(this, log, log2, (byte) 5));
        this.k.addListener(new qg4(this, (byte) 8));
        this.k.start();
    }

    public final void m() {
        vb9 vb9Var = this.n;
        if (vb9Var != null) {
            vb9Var.a.unregisterObserver(this.v);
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
            db5 db5Var = this.c;
            boolean z = db5Var.j;
            boolean z2 = db5Var.k;
            int i2 = db5Var.m;
            ab5 ab5Var = this.b;
            ab5Var.G1(db5Var);
            if (db5Var.l > 0 && db5Var.j == z && db5Var.k == z2 && db5Var.m == i2) {
                int i3 = this.s;
                if (i3 >= 0) {
                    Object obj = this.t;
                    if (obj != null) {
                        i3 = ab5Var.x1(obj);
                    } else {
                        i3 = Integer.MIN_VALUE;
                    }
                    if (i3 == Integer.MIN_VALUE) {
                        i3 = Math.min(this.s, db5Var.l - 1);
                    }
                }
                int i4 = db5Var.v;
                if (i4 >= 0) {
                    int i5 = db5Var.w;
                    if (!db5Var.o) {
                        int[] iArr = this.u;
                        if (iArr[0] >= 0 && iArr[1] >= 0) {
                            i = db5Var.m(i4, i3);
                        } else {
                            i = -1;
                        }
                        if (i >= 0) {
                            int i6 = (i / i4) - iArr[0];
                            int m = (db5Var.m(i5, i3) / i5) - iArr[1];
                            db5Var.x -= db5Var.n(i4) * i6;
                            db5Var.y -= db5Var.n(i5) * m;
                            db5Var.z -= i6 - m;
                        }
                        float b = db5Var.b(db5Var.x, i4);
                        float b2 = db5Var.b(db5Var.y, i5);
                        if (b != db5Var.x || b2 != db5Var.y) {
                            db5Var.x = b;
                            db5Var.y = b2;
                            db5Var.z = Math.round(((b - b2) * 2.0f) / (db5Var.n(i5) + db5Var.n(i4)));
                        }
                        if (db5Var.t == i4) {
                            f = db5Var.x;
                        } else {
                            f = db5Var.y;
                        }
                        db5Var.u = f;
                    }
                    db5Var.o(db5Var.B);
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
        this.b.l0();
    }

    public bb5(lla llaVar, ab5 ab5Var, int[] iArr) {
        this(llaVar, ab5Var, new db5(iArr));
    }
}
