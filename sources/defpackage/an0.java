package defpackage;

import android.graphics.Color;
public class an0 implements zm0 {
    public final f6c a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public an0(float f, int i, f6c f6cVar) {
        this.n = -1;
        this.r = m7c.b;
        this.a = f6cVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override
    public int C1() {
        a();
        if (b()) {
            return j6c.u0(j6c.ra, this.a);
        }
        return this.e;
    }

    @Override
    public int G0() {
        a();
        if (b() && Color.alpha(j6c.u0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.h;
    }

    @Override
    public final float J0() {
        if (b()) {
            return cm.O(1.0f);
        }
        return -1.0f;
    }

    @Override
    public final float K0() {
        if (b()) {
            return cm.O(2.25f);
        }
        return -1.0f;
    }

    @Override
    public int O() {
        a();
        if (b() && Color.alpha(j6c.u0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.f;
    }

    public final void a() {
        if (this.r != m7c.b) {
            d();
        }
    }

    public final boolean b() {
        if (this.n >= 0 && j6c.g1(this.a)) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (cm.B(j6c.u0(this.b, this.a)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void d() {
        this.r = m7c.b;
        this.d = j6c.p1(this.c, j6c.u0(this.b, this.a));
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
    public int j() {
        a();
        return this.d;
    }

    @Override
    public final float n1() {
        return cm.O(0.6f);
    }

    @Override
    public final int o1() {
        if (b()) {
            return j6c.u0(j6c.sa, this.a);
        }
        return 0;
    }

    @Override
    public final int z0() {
        if (b()) {
            return j6c.u0(this.n, this.a);
        }
        return 0;
    }

    public an0(int i, f6c f6cVar) {
        this(fk6.e(262144) ? 0.85f : 0.76f, i, f6cVar);
    }
}
