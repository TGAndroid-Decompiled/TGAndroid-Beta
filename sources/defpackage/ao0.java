package defpackage;

import android.graphics.Color;
public class ao0 implements zn0 {
    public final z6c a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public ao0(float f, int i, z6c z6cVar) {
        this.n = -1;
        this.r = f8c.b;
        this.a = z6cVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override
    public int A1() {
        a();
        if (b()) {
            return d7c.u0(d7c.ra, this.a);
        }
        return this.e;
    }

    @Override
    public int E0() {
        a();
        if (b() && Color.alpha(d7c.u0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.h;
    }

    @Override
    public final float I0() {
        if (b()) {
            return cn.O(1.0f);
        }
        return -1.0f;
    }

    @Override
    public final float J0() {
        if (b()) {
            return cn.O(2.25f);
        }
        return -1.0f;
    }

    public final void a() {
        if (this.r != f8c.b) {
            d();
        }
    }

    public final boolean b() {
        if (this.n >= 0 && d7c.h1(this.a)) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (cn.B(d7c.u0(this.b, this.a)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void d() {
        this.r = f8c.b;
        this.d = d7c.q1(this.c, d7c.u0(this.b, this.a));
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
    public int j0() {
        a();
        if (b() && Color.alpha(d7c.u0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.f;
    }

    @Override
    public final float k1() {
        return cn.O(0.6f);
    }

    @Override
    public int l1() {
        if (b()) {
            return d7c.u0(d7c.sa, this.a);
        }
        return 0;
    }

    @Override
    public int x0() {
        if (b()) {
            return d7c.u0(this.n, this.a);
        }
        return 0;
    }

    public ao0(int i, z6c z6cVar) {
        this(ml6.e(262144) ? 0.85f : 0.76f, i, z6cVar);
    }
}
