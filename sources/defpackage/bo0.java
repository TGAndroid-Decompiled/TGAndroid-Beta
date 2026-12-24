package defpackage;

import android.graphics.Color;
public class bo0 implements ao0 {
    public final h8c a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public bo0(float f, int i, h8c h8cVar) {
        this.n = -1;
        this.r = n9c.b;
        this.a = h8cVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override
    public int B1() {
        a();
        if (b()) {
            return l8c.u0(l8c.ra, this.a);
        }
        return this.e;
    }

    @Override
    public int F0() {
        a();
        if (b() && Color.alpha(l8c.u0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.h;
    }

    @Override
    public final float J0() {
        if (b()) {
            return cn.O(1.0f);
        }
        return -1.0f;
    }

    @Override
    public final float K0() {
        if (b()) {
            return cn.O(2.25f);
        }
        return -1.0f;
    }

    public final void a() {
        if (this.r != n9c.b) {
            d();
        }
    }

    public final boolean b() {
        if (this.n >= 0 && l8c.h1(this.a)) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (cn.B(l8c.u0(this.b, this.a)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void d() {
        this.r = n9c.b;
        this.d = l8c.q1(this.c, l8c.u0(this.b, this.a));
        if (c()) {
            this.f = 687865855;
            this.h = 352321535;
            this.e = 0;
            return;
        }
        this.f = -1;
        this.h = -1;
        this.e = 536870912;
    }

    @Override
    public int i() {
        a();
        return this.d;
    }

    @Override
    public int k0() {
        a();
        if (b() && Color.alpha(l8c.u0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.f;
    }

    @Override
    public final float l1() {
        return cn.O(0.6f);
    }

    @Override
    public int m1() {
        if (b()) {
            return l8c.u0(l8c.sa, this.a);
        }
        return 0;
    }

    @Override
    public int y0() {
        if (b()) {
            return l8c.u0(this.n, this.a);
        }
        return 0;
    }

    public bo0(int i, h8c h8cVar) {
        this(ol6.e(262144) ? 0.85f : 0.76f, i, h8cVar);
    }
}
